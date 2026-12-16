package com.aquafarm.bassin.entity;

import jakarta.persistence.*;
import lombok.*;

@Getter @Setter @NoArgsConstructor
@Entity
public class Ferme {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String nom;
    private String localisation;
    // Adresse qui recevra les alertes sur la qualité de l'eau
    private String emailResponsable;
}
