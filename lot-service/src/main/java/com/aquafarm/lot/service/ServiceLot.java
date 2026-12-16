package com.aquafarm.lot.service;

import com.aquafarm.lot.clients.BassinRestClient;
import com.aquafarm.lot.entity.LotPoisson;
import com.aquafarm.lot.model.Bassin;
import com.aquafarm.lot.repository.LotPoissonRepository;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ServiceLot implements IServiceLot {

    private final LotPoissonRepository lotRepository;
    private final BassinRestClient bassinRestClient;

    @Override
    public List<LotPoisson> getAllLots() {
        return lotRepository.findAll().stream().map(this::ajouterDetailBassin).toList();
    }

    @Override
    public List<LotPoisson> getLotsByBassin(int bassinId) {
        return lotRepository.findByBassinId(bassinId).stream().map(this::ajouterDetailBassin).toList();
    }

    @Override
    public LotPoisson getLotById(int id) {
        return ajouterDetailBassin(chercherLot(id));
    }

    @Override
    public LotPoisson addLot(LotPoisson lot) {
        lot.setId(null); // force une création
        return enregistrer(lot);
    }

    @Override
    public LotPoisson updateLot(int id, LotPoisson lot) {
        chercherLot(id); // erreur 404 si le lot n'existe pas
        lot.setId(id);
        return enregistrer(lot);
    }

    @Override
    public void deleteLot(int id) {
        lotRepository.delete(chercherLot(id));
    }

    // Partie commune à l'ajout et à la modification
    private LotPoisson enregistrer(LotPoisson lot) {
        if (lot.getNombre() <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Le nombre de poissons doit être positif");
        }
        // 1er usage d'OpenFeign : le bassin existe-t-il ?
        Bassin bassin = verifierBassin(lot.getBassinId());
        // Puis : a-t-il assez de place ?
        verifierCapacite(lot, bassin);

        if (lot.getDateMiseEnCharge() == null) {
            lot.setDateMiseEnCharge(LocalDate.now());
        }
        LotPoisson enregistre = lotRepository.save(lot);
        enregistre.setBassin(bassin);
        return enregistre;
    }

    // Vérification obligatoire : sans réponse de bassin-service, on refuse le lot
    private Bassin verifierBassin(int bassinId) {
        try {
            return bassinRestClient.getBassinById(bassinId);
        } catch (FeignException.NotFound e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Bassin introuvable : " + bassinId);
        } catch (FeignException e) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,
                    "bassin-service est indisponible, réessayez plus tard");
        }
    }

    // Règle métier : le total des poissons ne dépasse pas la capacité du bassin
    private void verifierCapacite(LotPoisson lot, Bassin bassin) {
        int dejaPresents = lotRepository.findByBassinId(lot.getBassinId()).stream()
                .filter(l -> !l.getId().equals(lot.getId())) // ignore le lot en cours de modification
                .mapToInt(LotPoisson::getNombre)
                .sum();
        int placesLibres = bassin.getCapaciteMax() - dejaPresents;
        if (lot.getNombre() > placesLibres) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "Capacité dépassée : il reste " + placesLibres + " places dans " + bassin.getNom());
        }
    }

    // 2ème usage d'OpenFeign : compléter l'affichage avec le détail du bassin.
    // Ici une panne n'est pas bloquante : le lot est affiché sans son bassin.
    private LotPoisson ajouterDetailBassin(LotPoisson lot) {
        try {
            lot.setBassin(bassinRestClient.getBassinById(lot.getBassinId()));
        } catch (FeignException e) {
            lot.setBassin(null);
        }
        return lot;
    }

    private LotPoisson chercherLot(int id) {
        return lotRepository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Lot introuvable : " + id));
    }
}
