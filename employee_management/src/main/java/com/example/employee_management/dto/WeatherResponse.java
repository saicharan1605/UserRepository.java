package com.example.employee_management.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class WeatherResponse {
    
    @JsonProperty("name")
    private String name;
    
    @JsonProperty("sys")
    private SystemData sys;
    
    @JsonProperty("main")
    private MainData main;
    
    @JsonProperty("weather")
    private List<Weather> weather;
    
    @JsonProperty("wind")
    private Wind wind;
    
    @JsonProperty("clouds")
    private Clouds clouds;
    
    // Getters and Setters
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public SystemData getSys() {
        return sys;
    }
    
    public void setSys(SystemData sys) {
        this.sys = sys;
    }
    
    public MainData getMain() {
        return main;
    }
    
    public void setMain(MainData main) {
        this.main = main;
    }
    
    public List<Weather> getWeather() {
        return weather;
    }
    
    public void setWeather(List<Weather> weather) {
        this.weather = weather;
    }
    
    public Wind getWind() {
        return wind;
    }
    
    public void setWind(Wind wind) {
        this.wind = wind;
    }
    
    public Clouds getClouds() {
        return clouds;
    }
    
    public void setClouds(Clouds clouds) {
        this.clouds = clouds;
    }
    
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class SystemData {
        @JsonProperty("country")
        private String country;
        
        public String getCountry() {
            return country;
        }
        
        public void setCountry(String country) {
            this.country = country;
        }
    }
    
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class MainData {
        @JsonProperty("temp")
        private Double temp;
        
        @JsonProperty("feels_like")
        private Double feelsLike;
        
        @JsonProperty("humidity")
        private Integer humidity;
        
        @JsonProperty("pressure")
        private Double pressure;
        
        public Double getTemp() {
            return temp;
        }
        
        public void setTemp(Double temp) {
            this.temp = temp;
        }
        
        public Double getFeelsLike() {
            return feelsLike;
        }
        
        public void setFeelsLike(Double feelsLike) {
            this.feelsLike = feelsLike;
        }
        
        public Integer getHumidity() {
            return humidity;
        }
        
        public void setHumidity(Integer humidity) {
            this.humidity = humidity;
        }
        
        public Double getPressure() {
            return pressure;
        }
        
        public void setPressure(Double pressure) {
            this.pressure = pressure;
        }
    }
    
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Weather {
        @JsonProperty("main")
        private String main;
        
        @JsonProperty("description")
        private String description;
        
        public String getMain() {
            return main;
        }
        
        public void setMain(String main) {
            this.main = main;
        }
        
        public String getDescription() {
            return description;
        }
        
        public void setDescription(String description) {
            this.description = description;
        }
    }
    
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Wind {
        @JsonProperty("speed")
        private Double speed;
        
        public Double getSpeed() {
            return speed;
        }
        
        public void setSpeed(Double speed) {
            this.speed = speed;
        }
    }
    
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Clouds {
        @JsonProperty("all")
        private Double all;
        
        public Double getAll() {
            return all;
        }
        
        public void setAll(Double all) {
            this.all = all;
        }
    }
}
