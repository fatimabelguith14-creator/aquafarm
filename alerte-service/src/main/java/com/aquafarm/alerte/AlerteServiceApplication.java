package com.aquafarm.alerte;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Microservice qui consomme les alertes de RabbitMQ, les enregistre et envoie un email
@SpringBootApplication
public class AlerteServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(AlerteServiceApplication.class, args);
    }
}
