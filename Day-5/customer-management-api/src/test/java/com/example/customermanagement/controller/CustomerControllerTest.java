package com.example.customermanagement.controller;

import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import com.example.customermanagement.dto.CustomerResponse;
import com.example.customermanagement.service.CustomerService;

@WebMvcTest(CustomerController.class)
class CustomerControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CustomerService customerService;

    @Test
    void shouldReturnMatchingCustomersFromSearchEndpoint() throws Exception {
        when(customerService.searchByName("him")).thenReturn(List.of(
                new CustomerResponse(1L, "Himesh Reddy", "himesh@example.com")
        ));

        mockMvc.perform(get("/api/customers/search").param("name", "him"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1))
                .andExpect(jsonPath("$[0].name").value("Himesh Reddy"))
                .andExpect(jsonPath("$[0].email").value("himesh@example.com"));

        verify(customerService).searchByName("him");
    }

    @Test
    void shouldReturnEmptyArrayWhenSearchHasNoMatches() throws Exception {
        when(customerService.searchByName("unknown")).thenReturn(List.of());

        mockMvc.perform(get("/api/customers/search").param("name", "unknown"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$").isEmpty());
    }
}
