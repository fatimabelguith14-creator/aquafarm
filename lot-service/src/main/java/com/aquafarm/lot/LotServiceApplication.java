package com.aquafarm.lot;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

// Microservice qui gère les lots de poissons placés dans les bassins
@SpringBootApplication
@EnableFeignClients // active les interfaces du package clients
public class LotServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(LotServiceApplication.class, args);
    }
}
