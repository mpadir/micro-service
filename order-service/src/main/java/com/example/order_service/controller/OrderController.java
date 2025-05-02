package com.example.order_service.controller;

import com.example.order_service.dto.CreateOrderRequest;
import com.example.order_service.dto.OrderResponseDTO;
import com.example.order_service.model.Order;
import com.example.order_service.service.OrderExportService;
import com.example.order_service.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/order")
public class OrderController {

    private final OrderService orderService;

    private final OrderExportService exportService;

    public OrderController(OrderService orderService, OrderExportService exportService) {
        this.orderService = orderService;
        this.exportService = exportService;
    }

    @PostMapping("/create")
    public ResponseEntity<OrderResponseDTO> createOrder(@RequestBody CreateOrderRequest order) {
        System.out.println(">>> DEBUG Order JSON: " + order);
        OrderResponseDTO createOrder = orderService.createOrder(order);
        return ResponseEntity.status(HttpStatus.CREATED).body(createOrder);
    }



    @PutMapping("/update/{id}")
    public ResponseEntity<OrderResponseDTO> updateOrder(@PathVariable Long id, @RequestBody CreateOrderRequest order) {
        OrderResponseDTO updateOrder = orderService.updateOrder(id, order);
        return ResponseEntity.ok(updateOrder);
    }

    @GetMapping("/getById/{id}")
    public ResponseEntity<OrderResponseDTO> getOrderById(@PathVariable Long id) {
        return ResponseEntity.ok(orderService.getOrderById(id));
    }

    @GetMapping("/getAll")
    @ResponseBody
    public ResponseEntity<List<OrderResponseDTO>> getAll() {
        List<OrderResponseDTO> orderList = orderService.getAll();
        return ResponseEntity.ok(orderList);
    }

    @GetMapping("/cutomer/{customerId}")
    @ResponseBody
    public ResponseEntity<List<OrderResponseDTO>> getOrderByCustomerId(@PathVariable Long customerId) {
        return  ResponseEntity.ok(orderService.getOrdersByCustomerId(customerId));
    }


    @GetMapping("/exportPdf/{id}")
    public ResponseEntity<byte[]> exportPdf(@PathVariable Long id) {
        byte[] data = exportService.exportOrderAsPdf(id).readAllBytes();
        return ResponseEntity.ok()
                .header("Content-Disposition", "attachment; filename=order_" + id + ".pdf")
                .contentType(MediaType.APPLICATION_PDF)
                .body(data);
    }

    @GetMapping("/exportHtml/{id}")
    public ResponseEntity<byte[]> exportHtml(@PathVariable Long id) {
        byte[] data = exportService.exportOrderAsHtml(id).readAllBytes();
        return ResponseEntity.ok()
                .header("Content-Disposition", "attachment; filename=order_" + id + ".html")
                .contentType(MediaType.TEXT_HTML)
                .body(data);
    }

    @GetMapping("/exportText/{id}")
    public ResponseEntity<byte[]> exportText(@PathVariable Long id) {
        byte[] data = exportService.exportOrderAsText(id).readAllBytes();
        return ResponseEntity.ok()
                .header("Content-Disposition", "attachment; filename=order_" + id + ".txt")
                .contentType(MediaType.TEXT_PLAIN)
                .body(data);
    }


}
