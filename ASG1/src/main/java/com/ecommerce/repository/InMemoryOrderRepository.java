package com.ecommerce.repository;

import com.ecommerce.entity.Order;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InMemoryOrderRepository implements OrderRepository{
    private final Map<String, Order> orders = new HashMap<>();

    @Override
    public Order findById(String orderId) {
        return null;
    }

    @Override
    public List<Order> findAll() {
        return List.of();
    }

    @Override
    public void save(Order order) {

    }
}
