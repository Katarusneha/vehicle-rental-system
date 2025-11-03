package com.example.Rental.dao;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {
    private static final Logger logger = LoggerFactory.getLogger(DatabaseConnection.class);

    // Use the MySQL details you provided
    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/RentalSystem?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "Snehakonali@14";

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            logger.error("MySQL JDBC Driver not found", e);
        }
    }

    public static Connection getConnection() throws SQLException {
        logger.debug("Opening DB connection to {}", JDBC_URL);
        return DriverManager.getConnection(JDBC_URL, DB_USER, DB_PASSWORD);
    }
}
