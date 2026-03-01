package com.ecommerce.service.impl;

import com.ecommerce.entity.OrderItem;
import com.ecommerce.entity.Product;
import com.ecommerce.entity.enums.PaymentMethod;
import com.ecommerce.factory.PaymentFactory;
import com.ecommerce.factory.SaleFactory;
import com.ecommerce.repository.ProductRepository;
import com.ecommerce.service.PaymentProcessor;
import com.ecommerce.service.PricingService;
import com.ecommerce.service.SaleProcessor;

import java.util.List;

public class PricingServiceImpl implements PricingService {
    private final SaleFactory saleFactory;
    private final PaymentFactory paymentFactory;
    private final ProductRepository productRepository;

    public PricingServiceImpl(SaleFactory saleFactory, PaymentFactory paymentFactory, ProductRepository productRepository) {
        this.saleFactory = saleFactory;
        this.paymentFactory = paymentFactory;
        this.productRepository = productRepository;
    }

    @Override
    public double calculateTotal(List<OrderItem> orderItems, PaymentMethod paymentMethod) {
        List<Product> products = productRepository.findAll();
        double total = 0;
        for(Product product : products){
            for(OrderItem orderItem : orderItems){
                if(orderItem.getProductId().equals(product.getProductId())){
                    SaleProcessor sale = saleFactory.create(product.getCategory());
                    total = total+  sale.processSale(product.getPrice());
                }
            }
        }
        PaymentProcessor payment = paymentFactory.create(paymentMethod);
        total = payment.processOrder(total);
        return total;
    }

}
