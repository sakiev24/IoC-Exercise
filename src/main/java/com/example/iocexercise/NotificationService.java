package com.example.iocexercise;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {
    private final MessageSender sender;

    // Use @Qualifier to specify which bean to inject
    public NotificationService(@Qualifier("smsMessageSender") MessageSender sender) {
        this.sender = sender;
    }

    public void notifyUser(String user, String message) {
        sender.send(user, message);
    }
}