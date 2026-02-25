package com.ecommerce.service.impl;

import com.ecommerce.factory.SaleFactory;
import com.ecommerce.service.OrderService;
import com.ecommerce.service.PaymentProcessor;
import com.ecommerce.service.SaleProcessor;
import com.ecommerce.service.StockService;

import java.util.ArrayList;
import java.util.List;

public class OrderServiceImpl implements OrderService {
    private PaymentProcessor paymentService;
    private StockService stockService;
    private SaleFactory saleFactory;

    private List<Object[]> orders = new ArrayList<>();
    private List<Object[]> products = new ArrayList<>();

    public OrderServiceImpl() {
        // Initialize sample products: [id, name, price, stock, category]
        products.add(new Object[]{"P001", "Laptop", 999.99, 50, "ELECTRONICS"});
        products.add(new Object[]{"P002", "T-Shirt", 29.99, 200, "CLOTHING"});
        products.add(new Object[]{"P003", "Coffee Beans", 15.99, 100, "FOOD"});
        products.add(new Object[]{"P004", "Headphones", 149.99, 75, "ELECTRONICS"});
    }

    @Override
    public String createOrder(String customerId, String customerEmail, List<String> productIds, String paymentMethod, String shippingAddress) {
        return "";
    }

    @Override
    public void cancelOrder(String orderId) {

    }

    @Override
    public void printAllOrders() {

    }
}
