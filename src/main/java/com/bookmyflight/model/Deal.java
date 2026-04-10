package com.bookmyflight.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

// Represents a special flight deal created by the marketing/admin team
@Entity
@Table(name = "deal")
public class Deal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fromCity;
    private String toCity;
    private double cost;
    private String tripType = "One Way";

    // Deal is only valid until this time (time-limited requirement)
    private LocalDateTime expiryTime;

    public Deal() {}

    public Deal(String fromCity, String toCity, double cost, LocalDateTime expiryTime) {
        this.fromCity = fromCity;
        this.toCity = toCity;
        this.cost = cost;
        this.expiryTime = expiryTime;
    }

    // Check if this deal is still valid
    public boolean isActive() {
        return LocalDateTime.now().isBefore(expiryTime);
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFromCity() { return fromCity; }
    public void setFromCity(String fromCity) { this.fromCity = fromCity; }

    public String getToCity() { return toCity; }
    public void setToCity(String toCity) { this.toCity = toCity; }

    public double getCost() { return cost; }
    public void setCost(double cost) { this.cost = cost; }

    public LocalDateTime getExpiryTime() { return expiryTime; }
    public void setExpiryTime(LocalDateTime expiryTime) { this.expiryTime = expiryTime; }

    public String getTripType() { return tripType != null ? tripType : "One Way"; }
    public void setTripType(String tripType) { this.tripType = tripType; }
}
