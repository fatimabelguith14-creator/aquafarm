package com.aquafarm.mesure;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

// Microservice qui enregistre les mesures de qualité de l'eau
// et publie une alerte dans RabbitMQ quand un seuil est dépassé
@SpringBootApplication
@EnableFeignClients
public class MesureServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(MesureServiceApplication.class, args);
    }
}
