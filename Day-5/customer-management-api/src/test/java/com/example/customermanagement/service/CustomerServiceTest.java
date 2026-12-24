package com.example.customermanagement.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import com.example.customermanagement.dto.CustomerResponse;
import com.example.customermanagement.model.Customer;
import com.example.customermanagement.repository.CustomerRepository;

@ExtendWith(MockitoExtension.class)
class CustomerServiceTest {

    @Mock
    private CustomerRepository customerRepository;

    @InjectMocks
    private CustomerService customerService;

    @Test
    void shouldReturnCustomersMatchingNameWithoutCaseSensitivity() {
        List<Customer> customers = List.of(
                new Customer(1L, "Himesh Reddy", "himesh@example.com"),
                new Customer(2L, "Himanshu", "himanshu@example.com")
        );

        when(customerRepository.findByNameContainingIgnoreCase("him"))
                .thenReturn(customers);

        List<CustomerResponse> result = customerService.searchByName("  him  ");

        assertEquals(2, result.size());
        assertEquals("Himesh Reddy", result.get(0).name());
        assertEquals("himanshu@example.com", result.get(1).email());
        verify(customerRepository).findByNameContainingIgnoreCase("him");
    }

    @Test
    void shouldReturnEmptyListWhenNoCustomerMatches() {
        when(customerRepository.findByNameContainingIgnoreCase("nobody"))
                .thenReturn(List.of());

        List<CustomerResponse> result = customerService.searchByName("nobody");

        assertEquals(0, result.size());
        verify(customerRepository).findByNameContainingIgnoreCase("nobody");
    }

    @Test
    void shouldRejectBlankSearchName() {
        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> customerService.searchByName("   ")
        );

        assertEquals(HttpStatus.BAD_REQUEST, exception.getStatusCode());
        verifyNoInteractions(customerRepository);
    }

    @Test
    void shouldRejectNullSearchName() {
        ResponseStatusException exception = assertThrows(
                ResponseStatusException.class,
                () -> customerService.searchByName(null)
        );

        assertEquals(HttpStatus.BAD_REQUEST, exception.getStatusCode());
        verifyNoInteractions(customerRepository);
    }
}
