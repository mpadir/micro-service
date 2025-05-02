package com.example.customer_service.service;

import com.example.customer_service.model.Customer;

import java.util.List;

public interface CustomerService {

    Customer create(Customer customer);
    Customer update(Long id, Customer customer);
    void delete(Long id);
    Customer getById(Long id);
    List<Customer> getAll();
    List<Customer> searchByFirstName(String firstName);
    Customer updateOrderPermission(Long id, Boolean canOrder);

}
