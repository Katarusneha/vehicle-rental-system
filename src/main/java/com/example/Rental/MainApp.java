package com.example.Rental;

import com.example.Rental.exception.EntityNotFoundException;
import com.example.Rental.exception.ValidationException;
import com.example.Rental.model.Customer;
import com.example.Rental.model.Vehicle;
import com.example.Rental.model.Booking;
import com.example.Rental.service.BookingService;
import com.example.Rental.service.CustomerService;
import com.example.Rental.service.VehicleService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class MainApp {
    private static final Logger logger = LoggerFactory.getLogger(MainApp.class);

    private final CustomerService customerService = new CustomerService();
    private final VehicleService vehicleService = new VehicleService();
    private final BookingService bookingService = new BookingService();

    public static void main(String[] args) {
        MainApp app = new MainApp();
        app.run();
    }

    public void run() {
        Scanner sc = new Scanner(System.in);
        logger.info("Vehicle Rental System Started");
        while (true) {
            printMenu();
            System.out.print("Choose option: ");
            String opt = sc.nextLine().trim();
            try {
                switch (opt) {
                    case "1": addCustomer(sc); break;
                    case "2": listCustomers(); break;
                    case "3": addVehicle(sc); break;
                    case "4": listVehicles(); break;
                    case "5": bookVehicle(sc); break;
                    case "6": listBookings(); break;
                    case "0": logger.info("Exiting..."); sc.close(); return;
                    default: System.out.println("Invalid option");
                }
            } catch (ValidationException | EntityNotFoundException ex) {
                logger.warn("Validation error: {}", ex.getMessage());
                System.out.println("Error: " + ex.getMessage());
            } catch (Exception ex) {
                logger.error("Unexpected error", ex);
                System.out.println("An unexpected error occurred: " + ex.getMessage());
            }
        }
    }

    private void printMenu() {
        System.out.println("\n--- Vehicle Rental System ---");
        System.out.println("1. Add Customer");
        System.out.println("2. List Customers");
        System.out.println("3. Add Vehicle");
        System.out.println("4. List Vehicles");
        System.out.println("5. Book Vehicle");
        System.out.println("6. List Bookings");
        System.out.println("0. Exit");
    }

    private void addCustomer(Scanner sc) {
        System.out.print("Enter name: ");
        String name = sc.nextLine();
        System.out.print("Enter email: ");
        String email = sc.nextLine();
        System.out.print("Enter phone: ");
        String phone = sc.nextLine();
        Customer c = customerService.addCustomer(name, email, phone);
        System.out.println("Customer created: " + c.getId());
    }

    private void listCustomers() {
        List<Customer> list = customerService.listAll();
        System.out.println("Customers:");
        list.forEach(System.out::println);
    }

    private void addVehicle(Scanner sc) {
        System.out.print("Make: ");
        String make = sc.nextLine();
        System.out.print("Model: ");
        String model = sc.nextLine();
        System.out.print("Plate number: ");
        String plate = sc.nextLine();
        System.out.print("Daily rate (numeric): ");
        BigDecimal rate = new BigDecimal(sc.nextLine().trim());
        Vehicle v = vehicleService.addVehicle(make, model, plate, rate);
        System.out.println("Vehicle created: " + v.getId());
    }

    private void listVehicles() {
        List<Vehicle> list = vehicleService.listAll();
        System.out.println("Vehicles:");
        list.forEach(System.out::println);
    }

    private void bookVehicle(Scanner sc) {
        System.out.print("Customer ID: ");
        int custId = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Vehicle ID: ");
        int vehId = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Start date (YYYY-MM-DD): ");
        LocalDate start = LocalDate.parse(sc.nextLine().trim());
        System.out.print("End date (YYYY-MM-DD): ");
        LocalDate end = LocalDate.parse(sc.nextLine().trim());
        Booking b = bookingService.bookVehicle(custId, vehId, start, end);
        System.out.println("Booking successful: " + b.getId() + " Total: " + b.getTotalAmount());
    }

    private void listBookings() throws Exception {
        // simple listing via BookingDao (reuse)
        var dao = new com.example.Rental.dao.BookingDao();
        var all = dao.findAll();
        System.out.println("Bookings:");
        all.forEach(System.out::println);
    }
}
