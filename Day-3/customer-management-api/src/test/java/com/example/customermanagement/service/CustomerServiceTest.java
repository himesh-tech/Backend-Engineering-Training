package com.example.customermanagement.service;

import com.example.customermanagement.dto.CustomerRequest;
import com.example.customermanagement.dto.CustomerResponse;
import com.example.customermanagement.repository.CustomerRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.web.server.ResponseStatusException;
import static org.junit.jupiter.api.Assertions.*;

class CustomerServiceTest {
    private CustomerService customerService;

    @BeforeEach
    void setUp() {
        customerService = new CustomerService(new CustomerRepository());
    }

    @Test
    void createAndFindCustomer() {
        CustomerResponse created = customerService.create(new CustomerRequest("Himesh", "himesh@example.com"));
        assertEquals(1L, created.id());
        assertEquals("Himesh", customerService.findById(created.id()).name());
        assertEquals(1, customerService.findAll().size());
    }

    @Test
    void updateCustomer() {
        CustomerResponse created = customerService.create(new CustomerRequest("Old Name", "old@example.com"));
        CustomerResponse updated = customerService.update(created.id(),
                new CustomerRequest("New Name", "new@example.com"));
        assertEquals("New Name", updated.name());
        assertEquals("new@example.com", updated.email());
    }

    @Test
    void deleteCustomer() {
        CustomerResponse created = customerService.create(new CustomerRequest("Himesh", "himesh@example.com"));
        customerService.delete(created.id());
        assertTrue(customerService.findAll().isEmpty());
    }

    @Test
    void missingCustomerReturnsNotFound() {
        ResponseStatusException exception = assertThrows(ResponseStatusException.class,
                () -> customerService.findById(99L));
        assertEquals(404, exception.getStatusCode().value());
    }
}
