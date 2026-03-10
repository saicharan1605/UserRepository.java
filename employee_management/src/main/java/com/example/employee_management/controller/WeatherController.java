package com.example.employee_management.controller;

import com.example.employee_management.dto.OpenWeatherResponse;
import com.example.employee_management.model.WeatherData;
import com.example.employee_management.service.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/weather")
public class WeatherController {
    
    @Autowired
    private WeatherService weatherService;
    
    @GetMapping("")
    public String showWeatherPage(Model model) {
        return "weather";
    }
    
    @PostMapping("/search")
    public String searchWeatherByCity(@RequestParam String city, Model model) {
        WeatherData weatherData = weatherService.getWeatherByCity(city);
        
        if (weatherData != null) {
            model.addAttribute("weather", weatherData);
            model.addAttribute("success", "Weather data fetched successfully!");
        } else {
            model.addAttribute("error", "Unable to fetch weather data for the city: " + city);
        }
        
        model.addAttribute("city", city);
        return "weather";
    }
    
    @GetMapping("/api/city/{city}")
    @ResponseBody
    public ResponseEntity<?> getWeatherByCity(@PathVariable String city) {
        WeatherData weatherData = weatherService.getWeatherByCity(city);
        
        if (weatherData != null) {
            return ResponseEntity.ok(weatherData);
        } else {
            return ResponseEntity.badRequest().body("{ \"error\": \"Weather data not found\" }");
        }
    }
    
    @GetMapping("/api/coordinates")
    @ResponseBody
    public ResponseEntity<?> getWeatherByCoordinates(
            @RequestParam Double latitude,
            @RequestParam Double longitude) {
        WeatherData weatherData = weatherService.getWeatherByCoordinates(latitude, longitude);
        
        if (weatherData != null) {
            return ResponseEntity.ok(weatherData);
        } else {
            return ResponseEntity.badRequest().body("{ \"error\": \"Weather data not found\" }");
        }
    }
    
    @GetMapping("/onecall")
    public String showOneCallWeatherPage() {
        return "onecall-weather";
    }
    
    @PostMapping("/onecall/search")
    public String searchOneCallWeather(
            @RequestParam Double latitude,
            @RequestParam Double longitude,
            Model model) {
        
        OpenWeatherResponse response = weatherService.getOneCallWeather(latitude, longitude);
        
        if (response != null && response.getCurrent() != null) {
            model.addAttribute("weather", response);
            model.addAttribute("success", "One Call API weather data fetched successfully!");
        } else {
            model.addAttribute("error", "Unable to fetch weather data for the coordinates");
        }
        
        model.addAttribute("latitude", latitude);
        model.addAttribute("longitude", longitude);
        return "onecall-weather";
    }
    
    @GetMapping("/api/onecall")
    @ResponseBody
    public ResponseEntity<?> getOneCallWeather(
            @RequestParam Double latitude,
            @RequestParam Double longitude) {
        OpenWeatherResponse response = weatherService.getOneCallWeather(latitude, longitude);
        
        if (response != null && response.getCurrent() != null) {
            return ResponseEntity.ok(response);
        } else {
            return ResponseEntity.badRequest().body("{ \"error\": \"Weather data not found\" }");
        }
    }
}
