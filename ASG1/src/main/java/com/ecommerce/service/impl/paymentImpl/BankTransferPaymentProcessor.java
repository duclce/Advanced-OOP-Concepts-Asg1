package com.ecommerce.service.impl.paymentImpl;

import com.ecommerce.service.PaymentProcessor;

public class BankTransferPaymentProcessor implements PaymentProcessor {
    @Override
    public double calculateTotalWithFee(double price) {
        return price;
    }
    @Override
    public boolean processPayment() {
        System.out.println("Waiting for bank transfer confirmation...");
        return true;
    }
}
