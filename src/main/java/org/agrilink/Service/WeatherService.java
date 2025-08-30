package org.agrilink.Service;
import org.agrilink.DTO.WeatherResponseDTO;
import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class WeatherService {

	@Value("${weather.api.key}")
	private String api_key;
	
	@Value("${weather.api.url}")
	private String base_url;
	
	public double rainfall;

    public WeatherResponseDTO getWeather(String city) 
	//public String getWeather(String city)
    {
        String url = base_url + "?q=" + city + "&appid=" + api_key + "&units=metric";
        RestTemplate restTemplate = new RestTemplate();
        
        String response=restTemplate.getForObject(url, String.class);
        
        JSONObject json=new JSONObject(response);
        double temp=json.getJSONObject("main").getDouble("temp");
        double humidity=json.getJSONObject("main").getDouble("humidity");
        String condition=json.getJSONArray("weather").getJSONObject(0).getString("description");
        
        //rainfall=json.getJSONObject("rain").getDouble("1h");
        
        WeatherResponseDTO weatherResponse=new WeatherResponseDTO();
        weatherResponse.setCity(city);
        weatherResponse.setTemperature(temp);
        weatherResponse.setHumidity(humidity);
        weatherResponse.setCondition(condition);
        
        weatherResponse.setSuggestion(getCropSuggestion(temp, humidity, condition));
        
        return weatherResponse;
        //return restTemplate.getForObject(url, String.class);
    }
    
    private String getCropSuggestion(double temp, double humidity, String condition) {
        if (temp > 35) return "🌡 Too hot! Consider mulching or shade nets.";
        if (humidity < 30) return "💧 Low humidity! Irrigation required.";
        if (condition.toLowerCase().contains("rain")) return "☔ Rain expected. Avoid irrigation today.";
        return "✅ Weather is normal. Continue regular farming practices.";
    }

}
