package com.aquafarm.bassin.dto;

import lombok.*;

// Objet échangé avec l'extérieur : l'entité Bassin n'est jamais exposée directement.
// Les informations utiles de la ferme sont "aplaties" dans le DTO.
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class BassinDto {
    // Integer et non int : facultatif dans le JSON d'un ajout
    private Integer id;
    private String nom;
    private String type;
    private int capaciteMax;
    private double oxygeneMin;
    private double temperatureMax;
    private int fermeId;
    // Remplis en lecture seulement, ignorés lors d'un ajout
    private String fermeNom;
    private String emailResponsable;
}
