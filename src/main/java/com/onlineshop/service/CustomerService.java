package com.onlineshop.service;

import com.onlineshop.model.Customer;
import com.onlineshop.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    public Customer getCustomerById(int id) {
        return customerRepository.findById(id);
    }

    public void registerCustomer(Customer customer) {
        if (customer.getName() == null || customer.getName().isBlank()) {
            throw new IllegalArgumentException("Customer name cannot be empty");
        }

        if (customer.getEmail() == null || !customer.getEmail().matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            throw new IllegalArgumentException("Please enter a valid email");
        }

        if (customer.getPhone() != null && !customer.getPhone().isBlank()) {
            String digits = customer.getPhone().replaceAll("\\D", "");
            if (digits.length() < 7) {
                throw new IllegalArgumentException("Phone number must contain at least 7 digits");
            }
        }

        customerRepository.save(customer);
    }}