package com.bookmyflight.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.bookmyflight.model.Booking;
import com.bookmyflight.model.Deal;
import com.bookmyflight.repository.BookingRepository;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final DealService dealService;

    public BookingService(BookingRepository bookingRepository, DealService dealService) {
        this.bookingRepository = bookingRepository;
        this.dealService = dealService;
    }

    public Booking createBooking(Long dealId, String customerName, String phoneNumber, String travelDate) {
        Deal deal = dealService.getDealById(dealId).orElse(null);

        if (deal == null || !deal.isActive()) {
            return null; 
        }

        Booking booking = new Booking();
        booking.setCustomerName(customerName);
        booking.setPhoneNumber(phoneNumber);
        booking.setDeal(deal);
        booking.setFromCity(deal.getFromCity());
        booking.setToCity(deal.getToCity());
        booking.setCost(deal.getCost());
        booking.setTripType(deal.getTripType());
        booking.setTravelDate(travelDate);
        booking.setBookingTime(LocalDateTime.now());
        return bookingRepository.save(booking);
    }

    public Booking createDirectBooking(String fromCity, String toCity, String tripType,
                                       double cost, String travelDate,
                                       String customerName, String phoneNumber) {
        Booking booking = new Booking();
        booking.setCustomerName(customerName);
        booking.setPhoneNumber(phoneNumber);
        booking.setFromCity(fromCity);
        booking.setToCity(toCity);
        booking.setTripType(tripType);
        booking.setCost(cost);
        booking.setTravelDate(travelDate);
        booking.setBookingTime(LocalDateTime.now());
        return bookingRepository.save(booking);
    }
}
