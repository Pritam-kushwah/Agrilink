package org.agrilink.Controller;

import org.agrilink.DTO.WeatherResponseDTO;
import org.agrilink.Service.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/weather")
public class WeatherCotroller {

	@Autowired
	private WeatherService weatherService;
	

	@GetMapping("/{city}")
	public ResponseEntity<WeatherResponseDTO> getWeather(@PathVariable String city)
	{
		WeatherResponseDTO response=weatherService.getWeather(city);
		return ResponseEntity.ok(response);
	//	return ResponseEntity.ok(weatherService.getWeather(city));
	}
}
