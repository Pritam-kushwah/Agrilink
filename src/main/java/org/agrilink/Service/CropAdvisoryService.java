package org.agrilink.Service;

import org.agrilink.DTO.CropRecommendationDTO;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientRequestException;
import org.springframework.web.reactive.function.client.WebClientResponseException;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class CropAdvisoryService {

    private final WebClient webClient;
	
	@Value("${gemini.api.url}")
	private String geminiApiUrl;
	
	@Value("${gemini.api.key}")
	private String geminiApiKey;
	
	public CropAdvisoryService(WebClient.Builder webClientBuilder)
	{
		this.webClient=webClientBuilder.build();
	}
	
	public String getRecommendations(String soilType, String season, String region)
	{
        //List<CropRecommendationDTO> recommendations = new ArrayList<>();
		String recommendations=null;

     // Build the prompt
     		String prompt = buildPrompt(soilType,season,region);
     		
     		// Craft a request
     		Map<String, Object> requestBody = Map.of(
     				"contents", new Object[] {
     						Map.of("parts",new Object[] {
     								Map.of("text",prompt)
     						})
     				}
     		);
     		
     		// Do request and get response
     		try {
     		    String response = webClient.post()
     		            .uri(geminiApiUrl + "?key=" + geminiApiKey)
     		            .header("Content-Type", "application/json")
     		            .bodyValue(requestBody)
     		            .retrieve()
     		            .bodyToMono(String.class)
     		            .block();

     		   recommendations = extractResponseContent(response);
     		} 
     		catch (Exception e) {
     		    e.printStackTrace();
     		}

        return recommendations;
    }
    
    private String extractResponseContent(String response)
    {
		try {
			ObjectMapper mapper=new ObjectMapper();
			JsonNode rootNode=mapper.readTree(response);
			return rootNode.path("candidates")
					.get(0)
					.path("content")
					.path("parts")
					.get(0)
					.path("text")
					.asText();
		}
		catch(Exception e)
		{
			return "Something wrong !";
		}
		
	}

	private String buildPrompt(String soilType, String season, String region)
	{
		StringBuilder prompt = new StringBuilder();
		prompt.append("You are an agricultural expert. Suggest the most suitable crops for farmers ")
        .append("based on the given conditions and rainfall condition of given region. Provide 3-4 best crop options along with short reasons. ")
        .append("Output should be simple, clear, and farmer-friendly.\n\n");

        prompt.append("Soil Type: ").append(soilType).append("\n");
        prompt.append("Season: ").append(season).append("\n");
        prompt.append("Region: ").append(region).append("\n");

        prompt.append("\nFormat response as:\n");
        prompt.append("- Crop: <crop name(English)/(Hindi)>\n");
        prompt.append("  Reason: <short reason(English)\nshort reason(Hindi)>\n");	
        
        return prompt.toString();
	}
}
