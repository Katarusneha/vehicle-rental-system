package com.example.Rental.service;

import com.example.Rental.dao.VehicleDao;
import com.example.Rental.exception.EntityNotFoundException;
import com.example.Rental.exception.ValidationException;
import com.example.Rental.model.Vehicle;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;

public class VehicleService {
    private final VehicleDao dao = new VehicleDao();

    public Vehicle addVehicle(String make, String model, String plate, BigDecimal dailyRate) {
        if (make == null || make.isEmpty()) throw new ValidationException("Make required");
        if (plate == null || plate.isEmpty()) throw new ValidationException("Plate number required");
        Vehicle v = new Vehicle();
        v.setMake(make);
        v.setModel(model);
        v.setPlateNumber(plate);
        v.setDailyRate(dailyRate);
        v.setAvailable(true);
        try {
            return dao.create(v);
        } catch (SQLException e) {
            throw new RuntimeException("DB error while creating vehicle", e);
        }
    }

    public Vehicle findById(int id) {
        try {
            Vehicle v = dao.findById(id);
            if (v == null) throw new EntityNotFoundException("Vehicle not found: " + id);
            return v;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Vehicle> listAll() {
        try {
            return dao.findAll();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void setAvailability(int vehicleId, boolean available) {
        try {
            dao.updateAvailability(vehicleId, available);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
