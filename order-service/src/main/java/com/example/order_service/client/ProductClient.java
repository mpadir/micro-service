package com.example.order_service.client;

import com.example.order_service.dto.ProductDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "product-service")
public interface ProductClient {
    @GetMapping("/api/products/getById/{id}")
    ProductDTO getProductById(@PathVariable("id") Long id);
}
