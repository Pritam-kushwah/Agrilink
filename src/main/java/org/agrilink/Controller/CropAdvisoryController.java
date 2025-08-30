package org.agrilink.Controller;

import java.util.List;

import org.agrilink.DTO.CropRecommendationDTO;
import org.agrilink.Service.CropAdvisoryService;
import org.agrilink.Service.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/crop-advisory")
public class CropAdvisoryController {

	@Autowired
    private CropAdvisoryService advisoryService;

    @GetMapping
    public ResponseEntity<String> getAdvisory(
            @RequestParam String soilType,
            @RequestParam String season,
            @RequestParam String region) 
    {
        return ResponseEntity.ok(advisoryService.getRecommendations(soilType, season, region));
    }
}
