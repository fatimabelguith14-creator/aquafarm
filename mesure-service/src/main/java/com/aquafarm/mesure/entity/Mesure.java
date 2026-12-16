package com.aquafarm.mesure.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Getter @Setter @NoArgsConstructor
@Entity
public class Mesure {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Integer id;

    // Double et non double : permet de détecter une valeur oubliée (null)
    private Double temperature; // °C
    private Double oxygene;     // mg/L
    private Double ph;

    private LocalDateTime dateMesure;
    private int bassinId; // bassin géré par bassin-service

    // Calculés par le service, jamais envoyés par l'utilisateur
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private boolean enAlerte;
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private String messageAlerte;
}
