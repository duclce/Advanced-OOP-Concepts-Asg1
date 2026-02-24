package com.ecommerce.service;

import java.util.List;

public interface OrderService {
    String createOrder(String customerId, String customerEmail, List<String> productIds,
                       String paymentMethod, String shippingAddress);
    void cancelOrder(String orderId);
    void printAllOrders();
}
