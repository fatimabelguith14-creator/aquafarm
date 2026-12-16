package com.aquafarm.lot.entity;

import com.aquafarm.lot.model.Bassin;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Getter @Setter @NoArgsConstructor
@Entity
public class LotPoisson {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @JsonProperty(access = JsonProperty.Access.READ_ONLY) // généré par la base
    private Integer id;
    private String espece;
    private int nombre;
    private double poidsMoyen; // en grammes
    private LocalDate dateMiseEnCharge;

    // Référence vers un bassin géré par un autre microservice
    private int bassinId;

    // Détail du bassin, récupéré par OpenFeign et jamais enregistré dans la table
    @Transient
    @JsonProperty(access = JsonProperty.Access.READ_ONLY)
    private Bassin bassin;
}
