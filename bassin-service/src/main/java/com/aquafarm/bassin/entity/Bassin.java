package com.aquafarm.bassin.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
@Entity
public class Bassin {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String nom;
    private String type;
    // Nombre maximum de poissons (sera vérifié par lot-service)
    private int capaciteMax;
    // Seuils de qualité de l'eau (seront utilisés par mesure-service)
    private double oxygeneMin;
    private double temperatureMax;

    // Plusieurs bassins appartiennent à une seule ferme
    @ManyToOne
    @JoinColumn(name = "ferme_id")
    private Ferme ferme;
}
