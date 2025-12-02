package com.example.reservation.controller;

import com.example.reservation.entity.Customer;
import com.example.reservation.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/customers")
public class CustomerController {
    @Autowired
    private CustomerService customerService;

    @GetMapping
    public ResponseEntity<List<Customer>> getAllCustomers() {
        return new ResponseEntity<>(customerService.getAllCustomers(), HttpStatus.OK);
    }

    @GetMapping("/{custName}")
    public ResponseEntity<Customer> getCustomerByName(@PathVariable String custName) {
        Customer customer = customerService.getCustomerByName(custName);
        return customer != null ? ResponseEntity.ok(customer) : ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<Customer> createCustomer(@RequestBody Customer customer) {
        return new ResponseEntity<>(customerService.saveCustomer(customer), HttpStatus.CREATED);
    }

    @PutMapping("/{custName}")
    public ResponseEntity<Customer> updateCustomer(@PathVariable String custName, @RequestBody Customer customer) {
        Customer existingCustomer = customerService.getCustomerByName(custName);
        if (existingCustomer != null) {
            customer.setCustName(custName);
            return new ResponseEntity<>(customerService.saveCustomer(customer), HttpStatus.OK);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{custName}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable String custName) {
        customerService.deleteCustomer(custName);
        return ResponseEntity.noContent().build();
    }
}