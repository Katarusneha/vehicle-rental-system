package com.example.Rental.model;

import java.time.LocalDateTime;
import java.math.BigDecimal;

public class Vehicle {
    private Integer id;
    private String make;
    private String model;
    private String plateNumber;
    private BigDecimal dailyRate;
    private boolean available;
    private LocalDateTime createdAt;

    public Vehicle() {}

    public Vehicle(Integer id, String make, String model, String plateNumber, BigDecimal dailyRate, boolean available) {
        this.id = id; this.make = make; this.model = model; this.plateNumber = plateNumber; this.dailyRate = dailyRate; this.available = available;
    }

    // getters/setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getMake() { return make; }
    public void setMake(String make) { this.make = make; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public String getPlateNumber() { return plateNumber; }
    public void setPlateNumber(String plateNumber) { this.plateNumber = plateNumber; }
    public java.math.BigDecimal getDailyRate() { return dailyRate; }
    public void setDailyRate(java.math.BigDecimal dailyRate) { this.dailyRate = dailyRate; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    @Override
    public String toString() {
        return "Vehicle{" + "id=" + id + ", make='" + make + '\'' + ", model='" + model + '\'' + ", plateNumber='" + plateNumber + '\'' + ", rate=" + dailyRate + ", available=" + available + '}';
    }
}
