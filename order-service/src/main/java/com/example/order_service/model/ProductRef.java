package com.example.order_service.model;

public class ProductRef {

    private Long id;
    private String productName;
    private String productSerialNumber;
    private String description;
    private Double price;
    private Integer stock;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getProductSerialNumber() {
        return productSerialNumber;
    }

    public void setProductSerialNumber(String productSerialNumber) {
        this.productSerialNumber = productSerialNumber;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Integer getStock() {
        return stock;
    }

    public void setStock(Integer stock) {
        this.stock = stock;
    }

    public ProductRef() {
    }

    public ProductRef(Long id, String productName, String productSerialNumber, String description, Double price, Integer stock) {
        this.id = id;
        this.productName = productName;
        this.productSerialNumber = productSerialNumber;
        this.description = description;
        this.price = price;
        this.stock = stock;
    }
}
