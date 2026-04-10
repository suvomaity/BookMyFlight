package com.bookmyflight.repository;

import com.bookmyflight.model.Booking;
import org.springframework.data.jpa.repository.JpaRepository;

// Repository Pattern - handles all DB operations for Booking
public interface BookingRepository extends JpaRepository<Booking, Long> {
}
