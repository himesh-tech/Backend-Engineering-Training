
package com.training;

public class Customer {
    private final int id;
    private final String name;
    private final String email;
    private final String phoneNumber;

    public Customer(int id, String name, String email, String phoneNumber) {
        if (id <= 0) {
            throw new IllegalArgumentException("Customer ID must be positive.");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Customer name is required.");
        }
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("Customer email is required.");
        }
        if (phoneNumber == null || phoneNumber.isBlank()) {
            throw new IllegalArgumentException("Customer phone number is required.");
        }

        this.id = id;
        this.name = name.strip();
        this.email = email.strip();
        this.phoneNumber = phoneNumber.strip();
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    @Override
    public String toString() {
        return id + " - " + name + " - " + email + " - " + phoneNumber;
    }
}
