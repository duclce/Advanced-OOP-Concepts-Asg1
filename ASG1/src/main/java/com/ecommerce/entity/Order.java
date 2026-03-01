package com.ecommerce.entity;

import com.ecommerce.entity.enums.PaymentMethod;

import java.util.List;

public class Order {
    private String orderId;
    private String customerEmail;
    private List<OrderItem> orderItems;
    private double total;
    private String status;
    private PaymentMethod paymentMethod;
    private String shippingAddress;

    public Order() {
    }

    public Order(String orderId, String customerEmail, List<OrderItem> orderItems, double total, String status, PaymentMethod paymentMethod, String shippingAddress) {
        this.orderId = orderId;
        this.customerEmail = customerEmail;
        this.status = status;
        this.orderItems = orderItems;
        this.total = total;
        this.paymentMethod = paymentMethod;
        this.shippingAddress = shippingAddress;
    }

    public String getOrderId() {
        return orderId;
    }

    public void setOrderId(String orderId) {
        this.orderId = orderId;
    }

    public String getcustomerEmail() {
        return customerEmail;
    }

    public void setcustomerEmail(String customerEmail) {
        this.customerEmail = customerEmail;
    }

    public List<OrderItem> getOrderItems() {
        return orderItems;
    }

    public void setOrderItems(List<OrderItem> orderItems) {
        this.orderItems = orderItems;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public PaymentMethod getPaymentMethod() {
        return paymentMethod;
    }

    public void setPaymentMethod(PaymentMethod paymentMethod) {
        this.paymentMethod = paymentMethod;
    }

    public String getShippingAddress() {
        return shippingAddress;
    }

    public void setShippingAddress(String shippingAddress) {
        this.shippingAddress = shippingAddress;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
