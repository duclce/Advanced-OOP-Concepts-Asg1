package com.ecommerce.service;

import com.ecommerce.entity.Order;
import com.ecommerce.entity.Product;
import com.ecommerce.factory.PaymentFactory;
import com.ecommerce.factory.SaleFactory;

import java.util.ArrayList;
import java.util.List;

public class Order1Service {
    private final SaleFactory saleFactory;
    private final PaymentFactory paymentFactory;
    private final NotificationService notificationService;
    private final StockService stockService = new StockService();

    private List<Order> orders = new ArrayList<>();
    List<Object[]> products = new ArrayList<>();

    public Order1Service(SaleFactory saleFactory, PaymentFactory paymentFactory, NotificationService notificationService) {
        this.saleFactory = saleFactory;
        this.paymentFactory = paymentFactory;
        this.notificationService = notificationService;
        products = stockService.initializeProductsWithStock();

    }

    public String createOrder(String customerId, String customerEmail, List<String> productIds,
                              String paymentMethod, String shippingAddress) {
        // Validate products and calculate total
        double total = 0;
        List<Product> orderItems = new ArrayList<>();

        for (String productId : productIds) {
            Object[] product = findProduct(products,productId);
            if (product == null) {
                System.out.println("ERROR: Product not found: " + productId);
                return null;
            }
            int stock = (Integer) product[3];
            if (stock <= 0) {
                System.out.println("ERROR: Out of stock: " + product[1]);
                return null;
            }

            double price = (Double) product[2];
            String category = (String) product[4];

            SaleProcessor saleProcessor = saleFactory.getSaleProcessor(category);
            price = saleProcessor.calculateAfterSaleDiscount(price);

            total += price;
            orderItems.add(new Product());

            // Update stock
            product[3] = stock - 1;
        }

        PaymentProcessor paymentProcessor = paymentFactory.getPaymentProcessor(paymentMethod);
        total = paymentProcessor.calculateTotalWithFee(total);

        // Process payment
        boolean paymentSuccess = paymentProcessor.processPayment();

        if (!paymentSuccess) {
            System.out.println("ERROR: Payment failed!");
            // Restore stock
            for (String productId : productIds) {
                Object[] product = findProduct(products,productId);
                product[3] = (Integer) product[3] + 1;
            }
            return null;
        }

        // Create order
        String orderId = "ORD-" + System.currentTimeMillis();
        orders.add(new Order(orderId, customerId, orderItems, total,"CONFIRMED", paymentMethod, shippingAddress));

        notificationService.sendConfirmationMail(customerEmail, orderId, total);

        // Log to file (simulated)
        System.out.println("[LOG] Order created: " + orderId + " for customer " + customerId);

        // Update analytics
        System.out.println("[ANALYTICS] New order: $" + total + " via " + paymentMethod);

        return orderId;
    }

    public void cancelOrder(String orderId) {
        for (Order order : orders) {
            if (order.getOrderId().equals(orderId)) {
                if (order.getStatus().equals("CONFIRMED")) {
                    order.setStatus("CANCELLED");

                    // Restore stock
                    List<Object[]> items = (List<Object[]>) order[2];
                    for (Object[] item : items) {
                        Object[] product = findProduct(products,(String) item[0]);
                        product[3] = (Integer) product[3] + 1;
                    }

                    System.out.println("[EMAIL] Your order " + orderId + " has been cancelled.");
                    System.out.println("[LOG] Order cancelled: " + orderId);
                } else {
                    System.out.println("ERROR: Cannot cancel order in status: " + order[4]);
                }
                return;
            }
        }
        System.out.println("ERROR: Order not found: " + orderId);
    }

    public void shipOrder(String orderId, String trackingNumber) {
        for (Object[] order : orders) {
            if (order[0].equals(orderId)) {
                if (order[4].equals("CONFIRMED")) {
                    order[4] = "SHIPPED";
                    System.out.println("[EMAIL] Your order " + orderId + " has been shipped!");
                    System.out.println("Tracking: " + trackingNumber);
                    System.out.println("[SMS] Order shipped: " + trackingNumber);
                    System.out.println("[LOG] Order shipped: " + orderId);
                }
                return;
            }
        }
    }

    private Object[] findProduct(List<Object[]> products, String productId) {
        for (Object[] product : products) {
            if (product[0].equals(productId)) {
                return product;
            }
        }
        return null;
    }

    public void printAllOrders() {
        for (Object[] order : orders) {
            System.out.println("Order: " + order[0] + " - Status: " + order[4] + " - Total: $" + order[3]);
        }
    }
}
