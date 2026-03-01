package com.ecommerce.service.impl;

import com.ecommerce.entity.OrderItem;
import com.ecommerce.entity.Product;
import com.ecommerce.repository.InMemoryProductRepository;
import com.ecommerce.service.StockService;

import java.util.List;

public class StockServiceImpl implements StockService {
    private final InMemoryProductRepository productRepository;

    public StockServiceImpl() {
        this.productRepository = new InMemoryProductRepository();
    }

    @Override
    public void reserveStock(List<OrderItem> orderItems) {
        List<Product> products = productRepository.findAll();
        for (Product product : products) {
            for(OrderItem orderItem : orderItems){
                if(orderItem.getProductId().equals(product.getProductId())){
                    product.setStock(product.getStock() - orderItem.getQuantity());
                }
            }
        }
    }

    @Override
    public void releaseStock(List<OrderItem> orderItems) {
        List<Product> products = productRepository.findAll();
        for (Product product : products) {
            for(OrderItem orderItem : orderItems){
                if(orderItem.getProductId().equals(product.getProductId())){
                    product.setStock(product.getStock() + orderItem.getQuantity());
                }
            }
        }
    }
}



