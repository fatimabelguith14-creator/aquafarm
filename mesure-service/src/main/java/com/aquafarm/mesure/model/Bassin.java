package com.aquafarm.mesure.model;

import lombok.*;

// Données du bassin reçues de bassin-service par OpenFeign (non entité)
@Getter @Setter @NoArgsConstructor
public class Bassin {
    private int id;
    private String nom;
    private double oxygeneMin;
    private double temperatureMax;
    private String fermeNom;
    private String emailResponsable;
}
