package com.vvspickles.vvspickles.models;

import jakarta.persistence.*;

@Entity
public class OrderItem extends BaseModel{
    private Long productId;  // Reference to Product
    private String productName;
    private Integer quantity;
    private Double price;
    @ManyToOne
    private Order order;

    // Getters
    public Long getProductId() {
        return productId;
    }

    public String getProductName() {
        return productName;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public Double getPrice() {
        return price;
    }

    // Setters
    public void setProductId(Long productId) {
        this.productId = productId;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public void setPrice(Double price) {
        this.price = price;
    }
}
