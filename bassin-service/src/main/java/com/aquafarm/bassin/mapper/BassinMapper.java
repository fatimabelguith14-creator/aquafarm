package com.aquafarm.bassin.mapper;

import com.aquafarm.bassin.dto.BassinDto;
import com.aquafarm.bassin.entity.Bassin;
import com.aquafarm.bassin.entity.Ferme;
import org.springframework.stereotype.Component;

// Convertit une entité en DTO et inversement
@Component
public class BassinMapper {

    public BassinDto toDto(Bassin bassin) {
        Ferme ferme = bassin.getFerme();
        return new BassinDto(
                bassin.getId(),
                bassin.getNom(),
                bassin.getType(),
                bassin.getCapaciteMax(),
                bassin.getOxygeneMin(),
                bassin.getTemperatureMax(),
                ferme.getId(),
                ferme.getNom(),
                ferme.getEmailResponsable());
    }

    // Copie les valeurs du DTO dans l'entité (sert à l'ajout et à la modification)
    public void copierDansEntite(BassinDto dto, Bassin bassin, Ferme ferme) {
        bassin.setNom(dto.getNom());
        bassin.setType(dto.getType());
        bassin.setCapaciteMax(dto.getCapaciteMax());
        bassin.setOxygeneMin(dto.getOxygeneMin());
        bassin.setTemperatureMax(dto.getTemperatureMax());
        bassin.setFerme(ferme);
    }
}
