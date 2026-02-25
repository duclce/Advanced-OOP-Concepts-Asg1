package com.ecommerce.service.impl.paymentImpl;

import com.ecommerce.service.PaymentProcessor;

public class CreditCartPaymentProcessor implements PaymentProcessor {
    @Override
    public double calculateTotalWithFee(double price) {
        return price * 1.03;
    }
    @Override
    public boolean processPayment() {
        System.out.println("Processing credit card payment...");
        return true;
    }
}
