package org.agrilink.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CropRecommendationDTO {
	
    private String crop;
    private String reason;
    private String season;
    private String soilType;
    private String demandLevel;
}

