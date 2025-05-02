package com.example.order_service.service;

import com.example.order_service.client.CustomerClient;
import com.example.order_service.client.ProductClient;
import com.example.order_service.dto.*;
import com.example.order_service.model.*;
import com.example.order_service.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderServiceImpl implements OrderService{

    private final OrderRepository orderRepository;

    private final CustomerClient customerClient;
    private final ProductClient productClient;


    public OrderServiceImpl(OrderRepository orderRepository, CustomerClient customerClient, ProductClient productClient) {
        this.orderRepository = orderRepository;
        this.customerClient = customerClient;
        this.productClient = productClient;

    }

    @Override
    public OrderResponseDTO createOrder(CreateOrderRequest request) {
        CustomerDTO customer = customerClient.getCustomerById(request.getCustomerId());
        if (customer == null || !Boolean.TRUE.equals(customer.getCanOrder())) {
            throw new RuntimeException("Bu müşteri sipariş veremez");
        }
        Order order = new Order();
        order.setCustomerId(customer.getId());
        order.setCustomerName(customer.getFirstName() + " " + customer.getLastName());
        order.setOrderDate(LocalDateTime.now());
        List<OrderItem> orderItems = new ArrayList<>();
        for (OrderItemDTO itemDto : request.getItems()) {
            ProductDTO product = productClient.getProductById(itemDto.getProductId());
            if (product == null) {
                throw new RuntimeException("Ürün bulunamadı: " + itemDto.getProductId());
            }
            OrderItem item = new OrderItem();
            item.setProductId(product.getId());
            item.setProductName(product.getProductName());
            item.setPrice(product.getPrice());
            item.setQuantity(itemDto.getQuantity());
            item.setOrder(order);
            orderItems.add(item);
        }
        order.setItems(orderItems);
        Order saved = orderRepository.save(order);
        return mapToDto(saved);
    }

    private OrderResponseDTO mapToDto(Order order) {
        List<OrderItemDTO> items = order.getItems().stream()
                .map(i -> new OrderItemDTO(i.getProductId(), i.getProductName(), i.getPrice(), i.getQuantity()))
                .toList();
        return new OrderResponseDTO(
                order.getId(),
                order.getCustomerId(),
                order.getCustomerName(),
                order.getOrderDate(),
                order.getStatus(),
                items
        );
    }


    @Override
    public OrderResponseDTO updateOrder(Long id, CreateOrderRequest request) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sipariş bulunamadı"));
        CustomerDTO customer = customerClient.getCustomerById(request.getCustomerId());
        if (customer == null || !Boolean.TRUE.equals(customer.getCanOrder())) {
            throw new RuntimeException("Müşteri sipariş veremez.");
        }
        order.setCustomerId(customer.getId());
        order.setCustomerName(customer.getFirstName() + " " + customer.getLastName());
        order.getItems().clear();
        List<OrderItem> updatedItems = request.getItems().stream().map(itemDto -> {
            ProductDTO product = productClient.getProductById(itemDto.getProductId());
            if (product == null) {
                throw new RuntimeException("Ürün bulunamadı: " + itemDto.getProductId());
            }
            return new OrderItem(
                    null,
                    product.getId(),
                    product.getProductName(),
                    product.getPrice(),
                    itemDto.getQuantity(),
                    order
            );
        }).toList();
        order.getItems().addAll(updatedItems);
        Order saved = orderRepository.save(order);
        return mapToDto(saved);
    }

    @Override
    public void deleteOrder(Long id) {
        if (!orderRepository.existsById(id)) {
            throw new RuntimeException("Sipariş bulunamadı");
        }
        orderRepository.deleteById(id);
    }


    @Override
    public OrderResponseDTO getOrderById(Long id) {
        Order order = orderRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sipariş bulunamadı"));
        return mapToDto(order);
    }

    @Override
    public List<OrderResponseDTO> getAll() {
        return orderRepository.findAll().stream().map(this::mapToDto).toList();
    }

    @Override
    public List<OrderResponseDTO> getOrdersByCustomerId(Long costumerId) {
        return orderRepository.findByCustomerId(costumerId).stream().map(this::mapToDto).toList();
    }

}
