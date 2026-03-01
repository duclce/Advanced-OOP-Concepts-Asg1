package com.ecommerce.service;

import com.ecommerce.entity.Order;
import com.ecommerce.entity.OrderItem;
import com.ecommerce.entity.enums.PaymentMethod;
import com.ecommerce.repository.OrderRepository;


import java.util.ArrayList;
import java.util.List;

public class Order1Service {

    private final StockService stockService;
    private final PricingService pricingService;
    private final ValidateService validateService;
    private final OrderRepository orderRepository;


    public Order1Service(StockService stockService,
                         PricingService pricingService,
                         ValidateService validateService,
                         OrderRepository orderRepository) {
        this.stockService = stockService;
        this.pricingService = pricingService;
        this.validateService = validateService;
        this.orderRepository = orderRepository;
    }

    public String createOrder(String customerId, String customerEmail, List<String> productIds,
                              PaymentMethod paymentMethod, String shippingAddress) {
        List<Order> orders = orderRepository.findAll();

        Order order = new Order();
        List<OrderItem> orderItems = new ArrayList<>();

        validateService.check(productIds);
        stockService.reserveStock(orderItems);
        order.setOrderItems(orderItems);
        order.setTotal(pricingService.calculateTotal(orderItems, paymentMethod));


        // Create order
        String orderId = "ORD-" + System.currentTimeMillis();
        order.setOrderId(orderId);
        order.setcustomerEmail(customerEmail);
        order.setPaymentMethod(paymentMethod);
        order.setShippingAddress(shippingAddress);
        order.setStatus("CONFIRMED");
        orderRepository.save(order);

        // Log to file (simulated)
        System.out.println("[LOG] Order created: " + orderId + " for customer " + customerId);

        // Update analytics
        System.out.println("[ANALYTICS] New order: $" + order.getTotal() + " via " + paymentMethod);

        return orderId;
    }

    public void cancelOrder(String orderId) {
        List<Order> orders = orderRepository.findAll();
        for (Order order : orders) {
            if (order.getOrderId().equals(orderId)) {
                if (order.getStatus().equals("CONFIRMED")) {
                    order.setStatus("CANCELLED");

                    // Restore stock
                    stockService.releaseStock(order.getOrderItems());

                    System.out.println("[EMAIL] Your order " + orderId + " has been cancelled.");
                    System.out.println("[LOG] Order cancelled: " + orderId);
                } else {
                    System.out.println("ERROR: Cannot cancel order in status: " + orderId);
                }
                return;
            }
        }
        System.out.println("ERROR: Order not found: " + orderId);
    }

    public void shipOrder(String orderId, String trackingNumber) {
        List<Order> orders = orderRepository.findAll();
        for (Order order : orders) {
            if (order.getOrderId().equals(orderId)) {
                if (order.getStatus().equals("CONFIRMED")) {
                    order.setStatus("SHIPPED");
                    System.out.println("[EMAIL] Your order " + orderId + " has been shipped!");
                    System.out.println("Tracking: " + trackingNumber);
                    System.out.println("[SMS] Order shipped: " + trackingNumber);
                    System.out.println("[LOG] Order shipped: " + orderId);
                }
                return;
            }
        }
    }

    public void printAllOrders() {
        List<Order> orders = orderRepository.findAll();
        for (Order order : orders) {
            System.out.println("Order: " + order.getOrderId() + " - Status: " + order.getStatus() + " - Total: $" + order.getTotal());
        }
    }
}
