package com.bookmyflight.repository;

import com.bookmyflight.model.City;
import org.springframework.data.jpa.repository.JpaRepository;

// Repository for city/airport data
public interface CityRepository extends JpaRepository<City, Long> {
    City findByCityName(String cityName);
}
