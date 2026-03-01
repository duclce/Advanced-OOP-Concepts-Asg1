package com.ecommerce.service.impl.paymentImpl;

import com.ecommerce.entity.Order;
import com.ecommerce.entity.enums.PaymentMethod;
import com.ecommerce.service.PaymentProcessor;

public class CreditCartPaymentProcessor implements PaymentProcessor {
    @Override
    public PaymentMethod paymentMethod() {
        return PaymentMethod.CREDIT_CARD;
    }

    @Override
    public double processOrder(double total) {
        return total * 1.03;
    }
}
