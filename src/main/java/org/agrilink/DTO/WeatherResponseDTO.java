package org.agrilink.DTO;

import lombok.Data;

@Data
public class WeatherResponseDTO {

	private String city;
    private double temperature;
    private double humidity;
    private String condition;
    private String suggestion;
}
