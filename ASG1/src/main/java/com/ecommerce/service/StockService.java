package com.ecommerce.service;

import com.ecommerce.entity.OrderItem;
import com.ecommerce.entity.Product;

import java.util.ArrayList;
import java.util.List;

public interface StockService {
    void reserveStock(List<OrderItem> orderItems);
    void releaseStock(List<OrderItem> orderItems);
}
