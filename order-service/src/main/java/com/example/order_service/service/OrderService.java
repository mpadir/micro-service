package com.example.order_service.service;

import com.example.order_service.dto.CreateOrderRequest;
import com.example.order_service.dto.OrderResponseDTO;
import com.example.order_service.model.Order;

import java.util.List;

public interface OrderService {

    OrderResponseDTO createOrder(CreateOrderRequest request);

    OrderResponseDTO updateOrder(Long id, CreateOrderRequest request);
    void deleteOrder(Long id);
    OrderResponseDTO getOrderById(Long id);
    List<OrderResponseDTO> getAll();
    List<OrderResponseDTO> getOrdersByCustomerId(Long costumerId);

}
