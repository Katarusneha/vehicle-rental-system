package com.example.Rental.dao;

import com.example.Rental.model.Vehicle;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class VehicleDao {
    private static final Logger logger = LoggerFactory.getLogger(VehicleDao.class);

    public Vehicle create(Vehicle v) throws SQLException {
        String sql = "INSERT INTO Vehicle (make, model, plate_number, daily_rate, available) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, v.getMake());
            ps.setString(2, v.getModel());
            ps.setString(3, v.getPlateNumber());
            ps.setBigDecimal(4, v.getDailyRate());
            ps.setBoolean(5, v.isAvailable());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    v.setId(rs.getInt(1));
                }
            }
            logger.info("Created vehicle: {}", v);
            return v;
        }
    }

    public Vehicle findById(int id) throws SQLException {
        String sql = "SELECT id, make, model, plate_number, daily_rate, available FROM Vehicle WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Vehicle v = new Vehicle();
                    v.setId(rs.getInt("id"));
                    v.setMake(rs.getString("make"));
                    v.setModel(rs.getString("model"));
                    v.setPlateNumber(rs.getString("plate_number"));
                    v.setDailyRate(rs.getBigDecimal("daily_rate"));
                    v.setAvailable(rs.getBoolean("available"));
                    return v;
                }
            }
            return null;
        }
    }

    public List<Vehicle> findAll() throws SQLException {
        String sql = "SELECT id, make, model, plate_number, daily_rate, available FROM Vehicle";
        List<Vehicle> list = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Vehicle v = new Vehicle();
                v.setId(rs.getInt("id"));
                v.setMake(rs.getString("make"));
                v.setModel(rs.getString("model"));
                v.setPlateNumber(rs.getString("plate_number"));
                v.setDailyRate(rs.getBigDecimal("daily_rate"));
                v.setAvailable(rs.getBoolean("available"));
                list.add(v);
            }
        }
        return list;
    }

    public void updateAvailability(int vehicleId, boolean available) throws SQLException {
        String sql = "UPDATE Vehicle SET available = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setBoolean(1, available);
            ps.setInt(2, vehicleId);
            ps.executeUpdate();
            logger.info("Updated availability of vehicle {} -> {}", vehicleId, available);
        }
    }
}
