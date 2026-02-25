package com.ecommerce.service;

import com.ecommerce.entity.Product;

import java.util.ArrayList;
import java.util.List;

public class StockService {
    private List<Product> products = new ArrayList<>();

    List<Object[]> initializeProductsWithStock() {
        products.add(new Product("P001", "Laptop", 999.99, 50, "ELECTRONICS"));
        products.add(new Product("P002", "T-Shirt", 29.99, 200, "CLOTHING"));
        products.add(new Product("P003", "Coffee Beans", 15.99, 100, "FOOD"));
        products.add(new Product("P004", "Headphones", 149.99, 75, "ELECTRONICS"));
        return products;
    }

    void updateStock(Object[] product, int quantity) {
        product[3] =
    }
}
