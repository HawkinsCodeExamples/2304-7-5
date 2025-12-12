package com.revature.lab.notification;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.KafkaListener;

@SpringBootApplication
public class NotificationServiceApp {

    public static void main(String[] args) {
        SpringApplication.run(NotificationServiceApp.class, args);
    }

    // TODO: Add @KafkaListener for "orders" topic
    public void listen(String message) {
        System.out.println("Notification Service Received: " + message);
    }
}
