package com.example.customer_service.controller;

import com.example.customer_service.model.Customer;
import com.example.customer_service.service.CustomerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService service;

    public CustomerController(CustomerService service) {
        this.service = service;
    }

    @PostMapping("/create")
    public ResponseEntity<Customer> create(@RequestBody Customer customer) {
        Customer createCustomer = service.create(customer);
        return ResponseEntity.ok(createCustomer);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Customer> updateCustomer(@PathVariable Long id,@RequestBody Customer customer) {
        Customer updateCustomer = service.update(id,customer);
        return ResponseEntity.ok(updateCustomer);
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/getById/{id}")
    public ResponseEntity<Customer> getCustomerById(@PathVariable Long id) {
        Customer customer = service.getById(id);
        return ResponseEntity.ok(customer);
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<Customer>> getAll() {
        List<Customer> customerList = service.getAll();
        return ResponseEntity.ok(customerList);
    }

    @GetMapping("/serach")
    public ResponseEntity<List<Customer>> searchByFirstName(@RequestParam String firstName) {
        List<Customer> customerList = service.searchByFirstName(firstName);
        return ResponseEntity.ok(customerList);
    }

    @PatchMapping("/updatePermission/{id}")
    public ResponseEntity<Customer> updateOrderPermission(@PathVariable Long id, @RequestParam Boolean canOrder) {
        Customer customer = service.updateOrderPermission(id,canOrder);
        return ResponseEntity.ok(customer);
    }

}
