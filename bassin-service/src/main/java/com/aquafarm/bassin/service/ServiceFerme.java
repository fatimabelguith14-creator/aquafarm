package com.aquafarm.bassin.service;

import com.aquafarm.bassin.entity.Ferme;
import com.aquafarm.bassin.repository.BassinRepository;
import com.aquafarm.bassin.repository.FermeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor // injection des dépendances par constructeur
public class ServiceFerme implements IServiceFerme {

    private final FermeRepository fermeRepository;
    private final BassinRepository bassinRepository;

    @Override
    public List<Ferme> getAllFermes() {
        return fermeRepository.findAll();
    }

    @Override
    public Ferme getFermeById(int id) {
        return fermeRepository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Ferme introuvable : " + id));
    }

    @Override
    public Ferme addFerme(Ferme ferme) {
        ferme.setId(0); // force une création, même si un id est envoyé
        return fermeRepository.save(ferme);
    }

    @Override
    public Ferme updateFerme(int id, Ferme ferme) {
        getFermeById(id); // erreur 404 si la ferme n'existe pas
        ferme.setId(id);
        return fermeRepository.save(ferme);
    }

    @Override
    public void deleteFerme(int id) {
        Ferme ferme = getFermeById(id);
        // Règle métier : on ne supprime pas une ferme qui a encore des bassins
        if (bassinRepository.existsByFermeId(id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Impossible de supprimer une ferme qui possède des bassins");
        }
        fermeRepository.delete(ferme);
    }
}
