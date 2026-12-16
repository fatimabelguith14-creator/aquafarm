package com.aquafarm.gateway;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// Point d'entrée unique : toutes les requêtes des clients passent par ici.
// Le routage est dynamique : aucune route n'est écrite dans le code,
// elles sont créées à partir des services inscrits dans Eureka.
@SpringBootApplication
public class GatewayServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(GatewayServiceApplication.class, args);
    }
}
