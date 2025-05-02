package com.example.product_service;

import com.example.product_service.repository.jpa.ProductRepository;
import com.example.product_service.repository.elasticsearch.ProductSearchRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.elasticsearch.repository.config.EnableElasticsearchRepositories;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories("com.example.product_service.repository.jpa")
@EnableElasticsearchRepositories("com.example.product_service.repository.elasticsearch")
@EntityScan(basePackages = "com.example.product_service.model")
public class ProductServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(ProductServiceApplication.class, args);
	}

}
