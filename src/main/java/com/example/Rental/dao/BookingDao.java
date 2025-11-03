package com.example.Rental.dao;

import com.example.Rental.model.Booking;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class BookingDao {
    private static final Logger logger = LoggerFactory.getLogger(BookingDao.class);

    public Booking create(Booking b) throws SQLException {
        String sql = "INSERT INTO Booking (customer_id, vehicle_id, start_date, end_date, total_amount) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, b.getCustomerId());
            ps.setInt(2, b.getVehicleId());
            ps.setDate(3, Date.valueOf(b.getStartDate()));
            ps.setDate(4, Date.valueOf(b.getEndDate()));
            ps.setBigDecimal(5, b.getTotalAmount());
            ps.executeUpdate();
            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) b.setId(rs.getInt(1));
            }
            logger.info("Created booking: {}", b);
            return b;
        }
    }

    public List<Booking> findAll() throws SQLException {
        String sql = "SELECT id, customer_id, vehicle_id, start_date, end_date, total_amount FROM Booking";
        List<Booking> list = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Booking b = new Booking();
                b.setId(rs.getInt("id"));
                b.setCustomerId(rs.getInt("customer_id"));
                b.setVehicleId(rs.getInt("vehicle_id"));
                b.setStartDate(rs.getDate("start_date").toLocalDate());
                b.setEndDate(rs.getDate("end_date").toLocalDate());
                b.setTotalAmount(rs.getBigDecimal("total_amount"));
                list.add(b);
            }
        }
        return list;
    }
}
