package com.aquafarm.bassin;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Microservice qui gère les fermes aquacoles et leurs bassins
@SpringBootApplication
public class BassinServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(BassinServiceApplication.class, args);
    }
}
