package com.example.order_service.service;

import com.example.order_service.model.Order;
import com.example.order_service.model.OrderItem;
import com.example.order_service.repository.OrderRepository;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintWriter;

@Service
public class OrderExportServiceImpl implements OrderExportService {

    private final OrderRepository orderRepository;

    public OrderExportServiceImpl(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Override
    public ByteArrayInputStream exportOrderAsPdf(Long orderId) {
        Order order = orderRepository.findById(orderId).orElseThrow(() -> new RuntimeException("Sipariş bulunamadı"));
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PrintWriter writer = new PrintWriter(out);
        writer.println("Sipariş Pdf - Id: " + order.getId());
        writer.println("Müsşteri: " + order.getCustomerName());
        writer.println("Tarih: " + order.getOrderDate());
        writer.println("Drum: " + order.getStatus());

        for (OrderItem item : order.getItems()) {
            writer.println("- " + item.getProductName() + "| Adet: " + item.getQuantity() + "| Fiyat: " + item.getQuantity());
        }
        writer.flush();
        return new ByteArrayInputStream(out.toByteArray());
    }

    @Override
    public ByteArrayInputStream exportOrderAsHtml(Long orderId) {
        Order order = orderRepository.findById(orderId).orElseThrow(() -> new RuntimeException("Sipariş bulunamadı"));
        StringBuilder html = new StringBuilder();
        html.append("<html><body><h1>Sipariş Bilgileri</h1>")
                .append("<p>Müşteri: ").append(order.getCustomerName()).append("</p>")
                .append("<p>Tarih: ").append(order.getOrderDate()).append("</p>")
                .append("<p>Durum: ").append(order.getStatus()).append("</p>")
                .append("<ul");
        for (OrderItem item : order.getItems()) {
            html.append("<li>").append(item.getProductName())
                    .append(" - Adet: ").append(item.getQuantity())
                    .append(" - Fiyat: ").append(item.getPrice())
                    .append("</li>");
        }
        html.append("</ul></body></html>");
        return new ByteArrayInputStream(html.toString().getBytes());
    }

    @Override
    public ByteArrayInputStream exportOrderAsText(Long orderId) {
        Order order = orderRepository.findById(orderId).orElseThrow(() -> new RuntimeException("Sipariş bulunamadı"));
        StringBuilder text = new StringBuilder();
        text.append("Sipariş Id: ").append(order.getId()).append("\n")
                .append("Müşteri: ").append(order.getCustomerName()).append("\n")
                .append("Tarih: ").append(order.getOrderDate()).append("\n")
                .append("Durum: ").append(order.getStatus()).append("\n")
                .append("Ürünler:\n");

        for (OrderItem item : order.getItems()) {
            text.append("- ").append(item.getProductName())
                    .append("(x").append(item.getQuantity()).append(") - ")
                    .append(item.getPrice()).append("₺\n");
        }


        return new ByteArrayInputStream(text.toString().getBytes());
    }
}
