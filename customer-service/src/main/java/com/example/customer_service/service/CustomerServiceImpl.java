package com.example.customer_service.service;

import com.example.customer_service.model.Customer;
import com.example.customer_service.repository.elasticsearch.CustomerSearchRepository;
import com.example.customer_service.repository.jpa.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository repository;
    private final CustomerSearchRepository searchRepository;

    public CustomerServiceImpl(CustomerRepository repository, CustomerSearchRepository searchRepository) {
        this.repository = repository;
        this.searchRepository = searchRepository;
    }

    @Override
    public Customer create(Customer customer) {
        Customer saved = repository.save(customer);
        searchRepository.save(saved);
        return saved;
    }

    @Override
    public Customer update(Long id, Customer customer) {

        Customer existingCustomer = repository.findById(id).orElseThrow(() -> new RuntimeException("Customer not found"));

        existingCustomer.setFirstName(customer.getFirstName());
        existingCustomer.setLastName(customer.getLastName());
        existingCustomer.setPhone(customer.getPhone());
        existingCustomer.setEmail(customer.getEmail());
        existingCustomer.setCanOrder(customer.getCanOrder());
        Customer update = repository.save(existingCustomer);
        searchRepository.save(update);
        return update;
    }

    @Override
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new RuntimeException("Customer not found");
        }

        repository.deleteById(id);
        searchRepository.deleteById(id);

    }

    @Override
    public Customer getById(Long id) {

        return repository.findById(id).orElseThrow(() -> new RuntimeException("Customer not found"));
    }

    @Override
    public List<Customer> getAll() {
        return repository.findAll();
    }

    @Override
    public List<Customer> searchByFirstName(String term) {
        return searchRepository.findByFirstNameContainingIgnoreCase(term);
    }

    @Override
    public Customer updateOrderPermission(Long id, Boolean canOrder) {
        Customer existingCustomer = repository.findById(id).orElseThrow(() -> new RuntimeException("Customer not found"));
        existingCustomer.setCanOrder(canOrder);
        repository.save(existingCustomer);
        return existingCustomer;
    }
}
