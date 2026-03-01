package com.ecommerce;

import com.ecommerce.entity.Product;
import com.ecommerce.entity.enums.PaymentMethod;
import com.ecommerce.factory.PaymentFactory;
import com.ecommerce.factory.SaleFactory;
import com.ecommerce.repository.InMemoryOrderRepository;
import com.ecommerce.repository.InMemoryProductRepository;
import com.ecommerce.repository.OrderRepository;
import com.ecommerce.repository.ProductRepository;
import com.ecommerce.service.*;
import com.ecommerce.service.impl.PricingServiceImpl;
import com.ecommerce.service.impl.StockServiceImpl;
import com.ecommerce.service.impl.ValidateServiceImpl;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        StockService stockService = new StockServiceImpl();
        ProductRepository productRepository = new InMemoryProductRepository();
        PricingService pricingService = new PricingServiceImpl(new SaleFactory(), new PaymentFactory(), productRepository);
        ValidateService validateService = new ValidateServiceImpl(productRepository);
        OrderRepository orderRepository = new InMemoryOrderRepository();

        Order1Service service = new Order1Service(stockService,pricingService,validateService,orderRepository);
        String orderId = service.createOrder(
                "CUST-001",
                "john@example.com",
                Arrays.asList("P001", "P002"),
                PaymentMethod.CREDIT_CARD,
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
