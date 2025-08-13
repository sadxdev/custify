package com.bashverse.custify.service;

import com.bashverse.custify.entity.Customer;
import com.bashverse.custify.repository.CustomerRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Service
public class CustomerService {
    private final CustomerRepository repo;

    public CustomerService(CustomerRepository repo) {
        this.repo = repo;
    }

    public List<Customer> getAllCustomers() {
        return repo.findAll();
    }

    public Customer addCustomer(@RequestParam Customer customer) {
        return repo.save(customer);
    }

}
