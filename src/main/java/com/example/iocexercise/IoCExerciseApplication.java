package com.example.iocexercise;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class IoCExerciseApplication implements CommandLineRunner {

    private final NotificationService notificationService;

    public IoCExerciseApplication(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    public static void main(String[] args) {
        SpringApplication.run(IoCExerciseApplication.class, args);
    }

    @Override
    public void run(String... args) {
        System.out.println("=== SPRING IOC DEMO ===");
        notificationService.notifyUser("user@example.com", "Welcome from Spring!");
    }
}