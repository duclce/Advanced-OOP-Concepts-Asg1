package com.ecommerce.factory;

import com.ecommerce.entity.enums.PaymentMethod;
import com.ecommerce.service.PaymentProcessor;

import java.util.Map;
import java.util.Objects;
import java.util.ServiceLoader;
import java.util.concurrent.ConcurrentHashMap;

public final class PaymentFactory {
    private final Map<PaymentMethod, PaymentProcessor> registry = new ConcurrentHashMap<>();

    public PaymentFactory() {
        ServiceLoader<PaymentProcessor> loader = ServiceLoader.load(PaymentProcessor.class);

        for (PaymentProcessor p : loader) {
            PaymentMethod method = Objects.requireNonNull(p.paymentMethod(), "processor.method()");
            if (registry.putIfAbsent(method, p) != null) {
                throw new IllegalStateException("Duplicate payment method: " + method);
            }
        }
    }

    public PaymentProcessor create(PaymentMethod method) {
        PaymentProcessor p = registry.get(method);
        if (p == null) throw new IllegalArgumentException("Unsupported payment method: " + method);
        return p;
    }
}
