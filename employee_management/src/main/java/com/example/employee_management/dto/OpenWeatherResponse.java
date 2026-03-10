package com.example.employee_management.dto;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class OpenWeatherResponse {
    
    @JsonProperty("lat")
    private Double latitude;
    
    @JsonProperty("lon")
    private Double longitude;
    
    @JsonProperty("timezone")
    private String timezone;
    
    @JsonProperty("current")
    private CurrentWeather current;
    
    @JsonProperty("hourly")
    private List<HourlyWeather> hourly;
    
    @JsonProperty("daily")
    private List<DailyWeather> daily;
    
    @JsonProperty("alerts")
    private List<Alert> alerts;
    
    // Getters and Setters
    public Double getLatitude() {
        return latitude;
    }
    
    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }
    
    public Double getLongitude() {
        return longitude;
    }
    
    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }
    
    public String getTimezone() {
        return timezone;
    }
    
    public void setTimezone(String timezone) {
        this.timezone = timezone;
    }
    
    public CurrentWeather getCurrent() {
        return current;
    }
    
    public void setCurrent(CurrentWeather current) {
        this.current = current;
    }
    
    public List<HourlyWeather> getHourly() {
        return hourly;
    }
    
    public void setHourly(List<HourlyWeather> hourly) {
        this.hourly = hourly;
    }
    
    public List<DailyWeather> getDaily() {
        return daily;
    }
    
    public void setDaily(List<DailyWeather> daily) {
        this.daily = daily;
    }
    
    public List<Alert> getAlerts() {
        return alerts;
    }
    
    public void setAlerts(List<Alert> alerts) {
        this.alerts = alerts;
    }
    
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class CurrentWeather {
        @JsonProperty("dt")
        private Long timestamp;
        
        @JsonProperty("temp")
        private Double temperature;
        
        @JsonProperty("feels_like")
        private Double feelsLike;
        
        @JsonProperty("humidity")
        private Integer humidity;
        
        @JsonProperty("pressure")
        private Integer pressure;
        
        @JsonProperty("wind_speed")
        private Double windSpeed;
        
        @JsonProperty("wind_deg")
        private Integer windDirection;
        
        @JsonProperty("clouds")
        private Integer cloudiness;
        
        @JsonProperty("visibility")
        private Integer visibility;
        
        @JsonProperty("weather")
        private List<Weather> weather;
        
        @JsonProperty("uvi")
        private Double uvIndex;
        
        // Getters and Setters
        public Long getTimestamp() {
            return timestamp;
        }
        
        public void setTimestamp(Long timestamp) {
            this.timestamp = timestamp;
        }
        
        public Double getTemperature() {
            return temperature;
        }
        
        public void setTemperature(Double temperature) {
            this.temperature = temperature;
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
        
        public Integer getPressure() {
            return pressure;
        }
        
        public void setPressure(Integer pressure) {
            this.pressure = pressure;
        }
        
        public Double getWindSpeed() {
            return windSpeed;
        }
        
        public void setWindSpeed(Double windSpeed) {
            this.windSpeed = windSpeed;
        }
        
        public Integer getWindDirection() {
            return windDirection;
        }
        
        public void setWindDirection(Integer windDirection) {
            this.windDirection = windDirection;
        }
        
        public Integer getCloudiness() {
            return cloudiness;
        }
        
        public void setCloudiness(Integer cloudiness) {
            this.cloudiness = cloudiness;
        }
        
        public Integer getVisibility() {
            return visibility;
        }
        
        public void setVisibility(Integer visibility) {
            this.visibility = visibility;
        }
        
        public List<Weather> getWeather() {
            return weather;
        }
        
        public void setWeather(List<Weather> weather) {
            this.weather = weather;
        }
        
        public Double getUvIndex() {
            return uvIndex;
        }
        
        public void setUvIndex(Double uvIndex) {
            this.uvIndex = uvIndex;
        }
    }
    
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class HourlyWeather {
        @JsonProperty("dt")
        private Long timestamp;
        
        @JsonProperty("temp")
        private Double temperature;
        
        @JsonProperty("feels_like")
        private Double feelsLike;
        
        @JsonProperty("humidity")
        private Integer humidity;
        
        @JsonProperty("wind_speed")
        private Double windSpeed;
        
        @JsonProperty("weather")
        private List<Weather> weather;
        
        @JsonProperty("pop")
        private Double precipitationProbability;
        
        public Long getTimestamp() {
            return timestamp;
        }
        
        public void setTimestamp(Long timestamp) {
            this.timestamp = timestamp;
        }
        
        public Double getTemperature() {
            return temperature;
        }
        
        public void setTemperature(Double temperature) {
            this.temperature = temperature;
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
        
        public Double getWindSpeed() {
            return windSpeed;
        }
        
        public void setWindSpeed(Double windSpeed) {
            this.windSpeed = windSpeed;
        }
        
        public List<Weather> getWeather() {
            return weather;
        }
        
        public void setWeather(List<Weather> weather) {
            this.weather = weather;
        }
        
        public Double getPrecipitationProbability() {
            return precipitationProbability;
        }
        
        public void setPrecipitationProbability(Double precipitationProbability) {
            this.precipitationProbability = precipitationProbability;
        }
    }
    
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class DailyWeather {
        @JsonProperty("dt")
        private Long timestamp;
        
        @JsonProperty("temp")
        private Temperature temperature;
        
        @JsonProperty("humidity")
        private Integer humidity;
        
        @JsonProperty("wind_speed")
        private Double windSpeed;
        
        @JsonProperty("weather")
        private List<Weather> weather;
        
        @JsonProperty("pop")
        private Double precipitationProbability;
        
        public Long getTimestamp() {
            return timestamp;
        }
        
        public void setTimestamp(Long timestamp) {
            this.timestamp = timestamp;
        }
        
        public Temperature getTemperature() {
            return temperature;
        }
        
        public void setTemperature(Temperature temperature) {
            this.temperature = temperature;
        }
        
        public Integer getHumidity() {
            return humidity;
        }
        
        public void setHumidity(Integer humidity) {
            this.humidity = humidity;
        }
        
        public Double getWindSpeed() {
            return windSpeed;
        }
        
        public void setWindSpeed(Double windSpeed) {
            this.windSpeed = windSpeed;
        }
        
        public List<Weather> getWeather() {
            return weather;
        }
        
        public void setWeather(List<Weather> weather) {
            this.weather = weather;
        }
        
        public Double getPrecipitationProbability() {
            return precipitationProbability;
        }
        
        public void setPrecipitationProbability(Double precipitationProbability) {
            this.precipitationProbability = precipitationProbability;
        }
    }
    
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Temperature {
        @JsonProperty("day")
        private Double day;
        
        @JsonProperty("min")
        private Double min;
        
        @JsonProperty("max")
        private Double max;
        
        @JsonProperty("night")
        private Double night;
        
        public Double getDay() {
            return day;
        }
        
        public void setDay(Double day) {
            this.day = day;
        }
        
        public Double getMin() {
            return min;
        }
        
        public void setMin(Double min) {
            this.min = min;
        }
        
        public Double getMax() {
            return max;
        }
        
        public void setMax(Double max) {
            this.max = max;
        }
        
        public Double getNight() {
            return night;
        }
        
        public void setNight(Double night) {
            this.night = night;
        }
    }
    
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Weather {
        @JsonProperty("id")
        private Integer id;
        
        @JsonProperty("main")
        private String main;
        
        @JsonProperty("description")
        private String description;
        
        @JsonProperty("icon")
        private String icon;
        
        public Integer getId() {
            return id;
        }
        
        public void setId(Integer id) {
            this.id = id;
        }
        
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
        
        public String getIcon() {
            return icon;
        }
        
        public void setIcon(String icon) {
            this.icon = icon;
        }
    }
    
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class Alert {
        @JsonProperty("event")
        private String event;
        
        @JsonProperty("start")
        private Long start;
        
        @JsonProperty("end")
        private Long end;
        
        @JsonProperty("description")
        private String description;
        
        public String getEvent() {
            return event;
        }
        
        public void setEvent(String event) {
            this.event = event;
        }
        
        public Long getStart() {
            return start;
        }
        
        public void setStart(Long start) {
            this.start = start;
        }
        
        public Long getEnd() {
            return end;
        }
        
        public void setEnd(Long end) {
            this.end = end;
        }
        
        public String getDescription() {
            return description;
        }
        
        public void setDescription(String description) {
            this.description = description;
        }
    }
}
