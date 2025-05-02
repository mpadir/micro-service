package com.example.order_service.client;

import com.example.order_service.dto.CustomerDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "customer-service")
public interface CustomerClient {
    @GetMapping("/api/customers/getById/{id}")
    CustomerDTO getCustomerById(@PathVariable("id") Long id);

}
