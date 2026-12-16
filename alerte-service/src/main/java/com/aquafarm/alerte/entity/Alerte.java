package com.aquafarm.alerte.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Getter @Setter @NoArgsConstructor
@Entity
public class Alerte {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private int mesureId;
    private int bassinId;
    private String bassinNom;
    private String fermeNom;
    private String emailResponsable;
    private String message;
    private LocalDateTime dateMesure;
    private boolean emailEnvoye;
    private boolean traitee; // passe à true quand un technicien a réglé le problème
}
