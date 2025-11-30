package com.example.iocexercise.manual;

public class ManualWiringDemo {
    public static void main(String[] args) {
        System.out.println("=== MANUAL WIRING DEMO ===");

        // Instantiate EmailMessageSender manually
        MessageSender emailSender = new EmailMessageSender();

        // Pass it into NotificationService via constructor
        NotificationService notificationService = new NotificationService(emailSender);

        // Call the method
        notificationService.notifyUser("user@example.com", "Welcome!");

        System.out.println("\n--- Switching to SMS ---");

        // Change implementation to SMS
        MessageSender smsSender = new SmsMessageSender();
        NotificationService smsNotificationService = new NotificationService(smsSender);
        smsNotificationService.notifyUser("+1234567890", "Welcome via SMS!");

        // Or reuse the same service with different sender
        // This would require changing the constructor or using setter injection
    }
}