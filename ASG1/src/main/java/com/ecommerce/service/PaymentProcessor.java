package com.ecommerce.service;

import com.ecommerce.entity.enums.PaymentMethod;

public interface PaymentProcessor {
    PaymentMethod paymentMethod();
    double processOrder(double total);

}
