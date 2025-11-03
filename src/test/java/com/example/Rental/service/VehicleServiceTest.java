package com.example.Rental.service;

import com.example.Rental.exception.ValidationException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

public class VehicleServiceTest {

    private final VehicleService vehicleService = new VehicleService();

    @Test
    public void addVehicle_shouldThrowValidationException_whenMakeIsNull() {
        ValidationException ex = assertThrows(ValidationException.class, () ->
                vehicleService.addVehicle(null, "ModelX", "MH00AA0000", BigDecimal.valueOf(1000))
        );
        assertTrue(ex.getMessage().toLowerCase().contains("make"));
    }

    @Test
    public void addVehicle_shouldThrowValidationException_whenMakeIsEmpty() {
        ValidationException ex = assertThrows(ValidationException.class, () ->
                vehicleService.addVehicle("   ", "ModelX", "MH00AA0000", BigDecimal.valueOf(1000))
        );
        assertTrue(ex.getMessage().toLowerCase().contains("make"));
    }

    @Test
    public void addVehicle_shouldThrowValidationException_whenPlateIsNull() {
        ValidationException ex = assertThrows(ValidationException.class, () ->
                vehicleService.addVehicle("Toyota", "ModelX", null, BigDecimal.valueOf(1000))
        );
        assertTrue(ex.getMessage().toLowerCase().contains("plate"));
    }

    @Test
    public void addVehicle_shouldThrowValidationException_whenPlateIsEmpty() {
        ValidationException ex = assertThrows(ValidationException.class, () ->
                vehicleService.addVehicle("Toyota", "ModelX", "   ", BigDecimal.valueOf(1000))
        );
        assertTrue(ex.getMessage().toLowerCase().contains("plate"));
    }

    @Test
    public void addVehicle_shouldAcceptNullModel_andThrowRuntimeExceptionFromDAO() {

        RuntimeException ex = assertThrows(RuntimeException.class, () ->
                vehicleService.addVehicle("Honda", null, "MH12TT1234", BigDecimal.valueOf(500))
        );

        assertNotNull(ex.getMessage());
    }
}
