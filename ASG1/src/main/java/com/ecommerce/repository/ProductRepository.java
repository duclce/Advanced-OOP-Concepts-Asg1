package com.ecommerce.repository;

import com.ecommerce.entity.Product;

import java.util.List;

public interface ProductRepository {
    Product findById(String productId);
    List<Product> findAll();
    void save(Product product);
}
