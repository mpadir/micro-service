package com.example.customer_service.repository.elasticsearch;

import com.example.customer_service.model.Customer;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;

import java.util.List;

public interface CustomerSearchRepository extends ElasticsearchRepository<Customer, Long> {

    List<Customer> findByFirstNameContainingIgnoreCase(String firstName);
    List<Customer> findByLastNameContainingIgnoreCase(String lastName);
    List<Customer> findByEmailContainingIgnoreCase(String email);

}
