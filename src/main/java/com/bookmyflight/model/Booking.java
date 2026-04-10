package com.bookmyflight.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

// Stores each flight booking made by a customer
@Entity
@Table(name = "booking")
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerName;

    // Phone number used instead of username/password (as per requirements)
    private String phoneNumber;

    private LocalDateTime bookingTime;

    // Link to the deal that was booked (null for direct bookings)
    @ManyToOne
    @JoinColumn(name = "deal_id")
    private Deal deal;

    // Fields used when booking directly (no deal)
    private String fromCity;
    private String toCity;
    private String tripType;
    private double cost;
    private String travelDate;

    public Booking() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public LocalDateTime getBookingTime() { return bookingTime; }
    public void setBookingTime(LocalDateTime bookingTime) { this.bookingTime = bookingTime; }

    public Deal getDeal() { return deal; }
    public void setDeal(Deal deal) { this.deal = deal; }

    public String getFromCity() { return fromCity; }
    public void setFromCity(String fromCity) { this.fromCity = fromCity; }

    public String getToCity() { return toCity; }
    public void setToCity(String toCity) { this.toCity = toCity; }

    public String getTripType() { return tripType; }
    public void setTripType(String tripType) { this.tripType = tripType; }

    public double getCost() { return cost; }
    public void setCost(double cost) { this.cost = cost; }

    public String getTravelDate() { return travelDate; }
    public void setTravelDate(String travelDate) { this.travelDate = travelDate; }

    // Helper getters — work for both deal-based and direct bookings
    public String getDisplayFrom() { return deal != null ? deal.getFromCity() : fromCity; }
    public String getDisplayTo() { return deal != null ? deal.getToCity() : toCity; }
    public String getDisplayTripType() { return deal != null ? deal.getTripType() : tripType; }
    public double getDisplayCost() { return deal != null ? deal.getCost() : cost; }
}
