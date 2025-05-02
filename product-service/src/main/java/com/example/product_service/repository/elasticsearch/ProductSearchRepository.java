package com.example.product_service.repository.elasticsearch;

import com.example.product_service.model.Product;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


public interface ProductSearchRepository extends ElasticsearchRepository<Product, Long> {

    List<Product> findByProductNameContainingIgnoreCase(String productName);

}
