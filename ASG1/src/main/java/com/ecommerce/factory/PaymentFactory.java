package com.ecommerce.factory;

import com.ecommerce.service.PaymentProcessor;
import com.ecommerce.service.impl.paymentImpl.BankTransferPaymentProcessor;
import com.ecommerce.service.impl.paymentImpl.CreditCartPaymentProcessor;
import com.ecommerce.service.impl.paymentImpl.PayPalPaymentProcessor;

public class PaymentFactory {
    public PaymentProcessor getPaymentProcessor(String paymentMethod) {
        switch (paymentMethod) {
            case "CREDIT_CARD": return new CreditCartPaymentProcessor();
            case "BANK_TRANSFER": return new BankTransferPaymentProcessor();
            case "PAYPAL": return new PayPalPaymentProcessor();
            default: throw new IllegalArgumentException("Invalid payment method: " + paymentMethod);
        }
    }
}
