package com.ecommerce.service;

public interface PaymentProcessor {
    double calculateTotalWithFee(double price);
    boolean processPayment();
}
