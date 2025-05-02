package com.example.order_service.dto;

import java.util.List;

public class CreateOrderRequest {

    private Long customerId;
    private List<OrderItemDTO> items;
    private String note;

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public List<OrderItemDTO> getItems() {
        return items;
    }

    public void setItems(List<OrderItemDTO> items) {
        this.items = items;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public CreateOrderRequest() {
    }

    public CreateOrderRequest(Long customerId, List<OrderItemDTO> items, String note) {
        this.customerId = customerId;
        this.items = items;
        this.note = note;
    }
}
