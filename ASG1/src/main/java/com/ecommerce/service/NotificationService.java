package com.ecommerce.service;

public class NotificationService {
    public void sendConfirmationMail(String customerEmail, String orderId, double total){
        System.out.println("Sending email to " + customerEmail + "...");
        System.out.println("Subject: Order Confirmed - " + orderId);
        System.out.println("Body: Your order total is $" + String.format("%.2f", total));
    }

    public void sendCancelOrderMail(String orderId){
        System.out.println("[EMAIL] Your order " + orderId + " has been cancelled.");
    }

    public void logCancelOrder(String orderId){
        System.out.println("[LOG] Order cancelled: " + orderId);
    }

}
