package com.example.Rental.service;

import com.example.Rental.dao.BookingDao;
import com.example.Rental.exception.EntityNotFoundException;
import com.example.Rental.exception.ValidationException;
import com.example.Rental.model.Booking;
import com.example.Rental.model.Vehicle;

import java.math.BigDecimal;
import java.time.temporal.ChronoUnit;
import java.sql.SQLException;
import java.time.LocalDate;

public class BookingService {
    private final BookingDao bookingDao = new BookingDao();
    private final VehicleService vehicleService = new VehicleService();

    public Booking bookVehicle(int customerId, int vehicleId, LocalDate startDate, LocalDate endDate) {
        if (startDate == null || endDate == null) throw new ValidationException("Dates required");
        if (endDate.isBefore(startDate)) throw new ValidationException("End date must be on/after start date");

        Vehicle vehicle = vehicleService.findById(vehicleId);
        if (!vehicle.isAvailable()) throw new ValidationException("Vehicle not available");

        long days = ChronoUnit.DAYS.between(startDate, endDate) + 1; // inclusive
        BigDecimal total = vehicle.getDailyRate().multiply(BigDecimal.valueOf(days));

        Booking b = new Booking();
        b.setCustomerId(customerId);
        b.setVehicleId(vehicleId);
        b.setStartDate(startDate);
        b.setEndDate(endDate);
        b.setTotalAmount(total);

        try {
            Booking created = bookingDao.create(b);
            // mark vehicle unavailable
            vehicleService.setAvailability(vehicleId, false);
            return created;
        } catch (SQLException e) {
            throw new RuntimeException("DB error while creating booking", e);
        }
    }
}
