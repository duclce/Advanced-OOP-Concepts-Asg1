package com.ecommerce.repository;

import com.ecommerce.entity.Order;

import java.util.List;

public interface OrderRepository {
    Order findById(String orderId);
    List<Order> findAll();
    void save(Order order);
}
