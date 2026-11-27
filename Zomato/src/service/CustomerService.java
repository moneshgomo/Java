package service;

import model.Customer;

public class CustomerService {

    public Customer createCustomer(String customerName, String email, String phoneNumber, String address) {

        if (customerName == null || customerName.isBlank()) {
            throw new IllegalArgumentException("Customer name is required");
        }

        if (customerName.length() < 3 || customerName.length() > 50) {
            throw new IllegalArgumentException(
                    "Name must be between 3 and 50 characters");
        }


        if (email == null || !email.matches(
                "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$")) {
            throw new IllegalArgumentException("Enter a valid email address");
        }


        if (phoneNumber == null || !phoneNumber.matches("[6-9]\\d{9}")) {
            throw new IllegalArgumentException("Enter a valid 10-digit Indian mobile number");
        }


        if (address == null || address.isBlank()) {
            throw new IllegalArgumentException("Customer address is required");
        }

        return new Customer(customerName, email, phoneNumber, address);
    }
}