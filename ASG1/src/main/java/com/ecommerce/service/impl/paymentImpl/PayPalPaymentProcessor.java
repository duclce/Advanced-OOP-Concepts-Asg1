package com.ecommerce.service.impl.paymentImpl;

import com.ecommerce.service.PaymentProcessor;

public class PayPalPaymentProcessor implements PaymentProcessor {
    @Override
    public double calculateTotalWithFee(double price) {
        return price * 1.025;
    }
    @Override
    public boolean processPayment() {
        System.out.println("Redirecting to PayPal...");
        return true;
    }
}
