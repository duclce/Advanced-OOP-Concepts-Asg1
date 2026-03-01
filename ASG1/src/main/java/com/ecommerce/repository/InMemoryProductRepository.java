package com.ecommerce.repository;

import com.ecommerce.entity.Product;
import com.ecommerce.entity.enums.Category;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InMemoryProductRepository implements ProductRepository{
    private final Map<String, Product> catalogs = new HashMap<>();

    public InMemoryProductRepository() {
        catalogs.put("P001",new Product("P001", "Laptop", 999.99, 50, Category.ELECTRONICS));
        catalogs.put("P002",new Product("P002", "T-Shirt", 29.99, 200, Category.CLOTHING));
        catalogs.put("P003",new Product("P003", "Coffee Beans", 15.99, 100, Category.FOOD));
        catalogs.put("P004",new Product("P004", "Headphones", 149.99, 75, Category.ELECTRONICS));
    }

    @Override
    public Product findById(String productId) {
        return catalogs.get(productId);
    }

    @Override
    public List<Product> findAll() {
        return new ArrayList<>(catalogs.values());
    }

    @Override
    public void save(Product product) {
        catalogs.put(product.getProductId(),product);
    }
}
