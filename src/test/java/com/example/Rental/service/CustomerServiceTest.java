package com.example.Rental.service;

import org.junit.jupiter.api.*;

import java.sql.Connection;
import java.sql.Statement;
import java.sql.DriverManager;

import com.example.Rental.dao.DatabaseConnection;
import com.example.Rental.model.Customer;

import static org.junit.jupiter.api.Assertions.*;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class CustomerServiceTest {

    // We will point DatabaseConnection to H2 for tests via system property hack:
    @BeforeAll
    public void setupDatabase() throws Exception {
        // create in-memory H2 DB with same schema
        String url = "jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1";
        System.setProperty("test.db.url", url);
        try (Connection conn = DriverManager.getConnection(url)) {
            try (Statement st = conn.createStatement()) {
                st.execute("CREATE TABLE Customer (id INT AUTO_INCREMENT PRIMARY KEY, name VARCHAR(150), email VARCHAR(150), phone VARCHAR(20), created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP)");
            }
        }
        // Note: The DatabaseConnection class in main code still points to MySQL. For a real project,
        // consider refactoring DatabaseConnection to read URL/user/pass from properties or env.
    }

    @Test
    public void testAddCustomerSimple() {
        // This test is mainly illustrative. For proper isolation, you should refactor DatabaseConnection to be configurable.
        CustomerService service = new CustomerService();
        assertThrows(RuntimeException.class, () -> service.addCustomer("", "a@b.com", "123")); // name required
    }
}
