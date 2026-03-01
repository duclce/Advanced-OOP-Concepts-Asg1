package com.ecommerce.service.impl.paymentImpl;

import com.ecommerce.entity.Order;
import com.ecommerce.entity.enums.PaymentMethod;
import com.ecommerce.service.PaymentProcessor;

public class BankTransferPaymentProcessor implements PaymentProcessor {

    @Override
    public PaymentMethod paymentMethod() {
        return PaymentMethod.BANK_TRANSFER;
    }

    @Override
    public double processOrder(double total) {
        return total;
    }
}
