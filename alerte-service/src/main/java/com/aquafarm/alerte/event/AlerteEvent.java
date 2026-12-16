package com.aquafarm.alerte.event;

import lombok.*;

import java.time.LocalDateTime;

// Structure du message échangé dans RabbitMQ (identique dans mesure-service et alerte-service).
// Il contient tout le nécessaire : alerte-service n'a besoin d'appeler aucun autre service.
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class AlerteEvent {
    private int mesureId;
    private int bassinId;
    private String bassinNom;
    private String fermeNom;
    private String emailResponsable;
    private String message;
    private LocalDateTime dateMesure;
}
