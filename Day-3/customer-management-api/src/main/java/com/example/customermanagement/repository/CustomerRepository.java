package com.example.customermanagement.repository;

import com.example.customermanagement.model.Customer;
import org.springframework.stereotype.Repository;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;

@Repository
public class CustomerRepository {
    private final HashMap<Long, Customer> customers = new HashMap<>();
    private long nextId = 1;

    public Customer save(Customer customer) {
        Customer saved = new Customer(nextId++, customer.name(), customer.email());
        customers.put(saved.id(), saved);
        return saved;
    }

    public List<Customer> findAll() {
        return new ArrayList<>(customers.values());
    }

    public Optional<Customer> findById(Long id) {
        return Optional.ofNullable(customers.get(id));
    }

    public Optional<Customer> update(Long id, Customer customer) {
        if (!customers.containsKey(id)) return Optional.empty();
        Customer updated = new Customer(id, customer.name(), customer.email());
        customers.put(id, updated);
        return Optional.of(updated);
    }

    public boolean deleteById(Long id) {
        return customers.remove(id) != null;
    }
}
