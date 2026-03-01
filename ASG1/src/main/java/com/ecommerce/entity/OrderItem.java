package com.ecommerce.entity;

public class OrderItem {
    private String productId;
    private int quantity;

    public OrderItem() {
    }

    public OrderItem(int quantity, String productId) {
        this.quantity = quantity;
        this.productId = productId;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
}
