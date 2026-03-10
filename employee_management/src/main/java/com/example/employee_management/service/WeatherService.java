package com.example.employee_management.service;

import com.example.employee_management.dto.OpenWeatherResponse;
import com.example.employee_management.dto.WeatherResponse;
import com.example.employee_management.model.WeatherData;
import com.example.employee_management.repository.WeatherRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WeatherService {
    
    @Autowired
    private WeatherRepository weatherRepository;
    
    @Autowired
    private RestTemplate restTemplate;
    
    @Value("${openweathermap.api.key}")
    private String apiKey;
    
    @Value("${openweathermap.api.url:https://api.openweathermap.org/data/2.5/weather}")
    private String apiUrl;
    
    @Value("${openweathermap.onecall.api.url:https://api.openweathermap.org/data/3.0/onecall}")
    private String oneCallApiUrl;
    
    public WeatherData getWeatherByCity(String city) {
        try {
            // Build the API URL
            String url = String.format("%s?q=%s&appid=%s&units=metric", apiUrl, city, apiKey);
            
            // Call OpenWeatherMap API
            WeatherResponse response = restTemplate.getForObject(url, WeatherResponse.class);
            
            if (response != null && response.getWeather() != null && !response.getWeather().isEmpty()) {
                // Create WeatherData object from response
                WeatherData weatherData = new WeatherData(
                    response.getName(),
                    response.getSys().getCountry(),
                    response.getMain().getTemp(),
                    response.getMain().getFeelsLike(),
                    response.getMain().getHumidity(),
                    response.getMain().getPressure(),
                    response.getWind().getSpeed(),
                    response.getWeather().get(0).getMain(),
                    response.getWeather().get(0).getDescription(),
                    response.getClouds().getAll()
                );
                
                // Save to database
                return weatherRepository.save(weatherData);
            }
            
        } catch (Exception e) {
            System.err.println("Error fetching weather data: " + e.getMessage());
        }
        
        return null;
    }
    
    public WeatherData getWeatherByCoordinates(Double latitude, Double longitude) {
        try {
            // Build the API URL with coordinates
            String url = String.format("%s?lat=%f&lon=%f&appid=%s&units=metric", 
                apiUrl, latitude, longitude, apiKey);
            
            // Call OpenWeatherMap API
            WeatherResponse response = restTemplate.getForObject(url, WeatherResponse.class);
            
            if (response != null && response.getWeather() != null && !response.getWeather().isEmpty()) {
                // Create WeatherData object from response
                WeatherData weatherData = new WeatherData(
                    response.getName(),
                    response.getSys().getCountry(),
                    response.getMain().getTemp(),
                    response.getMain().getFeelsLike(),
                    response.getMain().getHumidity(),
                    response.getMain().getPressure(),
                    response.getWind().getSpeed(),
                    response.getWeather().get(0).getMain(),
                    response.getWeather().get(0).getDescription(),
                    response.getClouds().getAll()
                );
                
                // Save to database
                return weatherRepository.save(weatherData);
            }
            
        } catch (Exception e) {
            System.err.println("Error fetching weather data: " + e.getMessage());
        }
        
        return null;
    }
    
    public OpenWeatherResponse getOneCallWeather(Double latitude, Double longitude) {
        try {
            // Build the One Call API URL - exclude unnecessary parts for better performance
            String url = String.format("%s?lat=%f&lon=%f&exclude=minutely&units=metric&appid=%s", 
                oneCallApiUrl, latitude, longitude, apiKey);
            
            // Call OpenWeatherMap One Call API 3.0
            OpenWeatherResponse response = restTemplate.getForObject(url, OpenWeatherResponse.class);
            
            return response;
            
        } catch (Exception e) {
            System.err.println("Error fetching One Call weather data: " + e.getMessage());
        }
        
        return null;
    }
}
