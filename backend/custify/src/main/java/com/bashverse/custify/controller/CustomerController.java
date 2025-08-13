package com.bashverse.custify.controller;

import com.bashverse.custify.entity.Customer;
import com.bashverse.custify.service.CustomerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
@CrossOrigin(origins = "https://localhost:3000") //Next.js dev server
public class CustomerController {
    private final CustomerService service;

    public CustomerController(CustomerService service) {
        this.service = service;
    }

    @GetMapping
    public List<Customer> getAllCustomers(){
        return service.getAllCustomers();
    }

    @PostMapping
    public Customer addCustomer(@RequestBody Customer customer){
     return service.addCustomer(customer);
    }
}
