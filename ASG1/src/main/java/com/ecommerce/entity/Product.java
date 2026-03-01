package com.ecommerce.entity;

import com.ecommerce.entity.enums.Category;

public class Product {
    private String productId;
    private String productName;
    private double price;
    private int stock;
    private Category category;

    public Product(String productId, String productName, double price, int stock, Category category) {
        this.productName = productName;
        this.productId = productId;
        this.price = price;
        this.stock = stock;
        this.category = category;
    }

    public String getProductId() {
        return productId;
    }

    public void setProductId(String productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }
}
