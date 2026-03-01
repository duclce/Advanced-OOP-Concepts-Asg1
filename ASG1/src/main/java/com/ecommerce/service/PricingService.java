package com.ecommerce.service;

import com.ecommerce.entity.Order;
import com.ecommerce.entity.OrderItem;
import com.ecommerce.entity.enums.PaymentMethod;

import java.util.List;

public interface PricingService {
    double calculateTotal(List<OrderItem> orderItems, PaymentMethod paymentMethod);
}
