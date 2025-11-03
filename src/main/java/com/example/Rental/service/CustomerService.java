package com.example.Rental.service;

import com.example.Rental.dao.CustomerDao;
import com.example.Rental.exception.EntityNotFoundException;
import com.example.Rental.exception.ValidationException;
import com.example.Rental.model.Customer;

import java.sql.SQLException;
import java.util.List;

public class CustomerService {
    private final CustomerDao dao = new CustomerDao();

    public Customer addCustomer(String name, String email, String phone) {
        if (name == null || name.trim().isEmpty()) throw new ValidationException("Name required");
        Customer c = new Customer();
        c.setName(name.trim());
        c.setEmail(email);
        c.setPhone(phone);
        try {
            return dao.create(c);
        } catch (SQLException e) {
            throw new RuntimeException("DB error while creating customer", e);
        }
    }

    public Customer findById(int id) {
        try {
            Customer c = dao.findById(id);
            if (c == null) throw new EntityNotFoundException("Customer not found with id " + id);
            return c;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Customer> listAll() {
        try {
            return dao.findAll();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
