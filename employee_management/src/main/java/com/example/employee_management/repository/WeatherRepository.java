package com.example.employee_management.repository;

import com.example.employee_management.model.WeatherData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface WeatherRepository extends JpaRepository<WeatherData, Long> {
    WeatherData findFirstByCityOrderByTimestampDesc(String city);
    List<WeatherData> findByCityOrderByTimestampDesc(String city);
}
