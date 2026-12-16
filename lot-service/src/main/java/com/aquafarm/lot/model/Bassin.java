package com.aquafarm.lot.model;

import lombok.*;

// Classe simple (non entité) : reçoit les données envoyées par bassin-service.
// On ne garde que les attributs utiles ici.
@Getter @Setter @NoArgsConstructor
public class Bassin {
    private int id;
    private String nom;
    private String type;
    private int capaciteMax;
    private String fermeNom;
}
