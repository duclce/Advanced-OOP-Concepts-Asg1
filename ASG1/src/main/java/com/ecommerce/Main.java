package com.ecommerce;

import com.ecommerce.factory.PaymentFactory;
import com.ecommerce.factory.SaleFactory;
import com.ecommerce.service.NotificationService;
import com.ecommerce.service.Order1Service;
import com.ecommerce.service.OrderService;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        PaymentFactory paymentFactory = new PaymentFactory();
        SaleFactory saleFactory = new SaleFactory();
        NotificationService notificationService = new NotificationService();
        Order1Service service = new Order1Service(saleFactory,paymentFactory,notificationService);
        String orderId = service.createOrder(
                "CUST-001",
                "john@example.com",
                Arrays.asList("P001", "P002"),
                "CREDIT_CARD",
                "123 Main St, City"
        );

        if (orderId != null) {
            System.out.println("\n=== Order Created: " + orderId + " ===\n");
            service.shipOrder(orderId, "TRACK-12345");
        }

        System.out.println("\n=== All Orders ===");
        service.printAllOrders();
    }
}
