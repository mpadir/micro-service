package com.example.product_service.service;

import com.example.product_service.model.Product;

import java.util.List;

public interface ProductService {

    Product create(Product product);
    Product update(Long id, Product product);
    void delete(Long id);

    Product getByID(Long id);
    List<Product> getAll();

    List<Product> searchByName(String keywoord);


}
