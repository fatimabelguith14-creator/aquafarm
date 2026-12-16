package com.aquafarm.alerte.service;

import com.aquafarm.alerte.entity.Alerte;
import com.aquafarm.alerte.event.AlerteEvent;
import com.aquafarm.alerte.repository.AlerteRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ServiceAlerte implements IServiceAlerte {

    private final AlerteRepository alerteRepository;
    private final ServiceEmail serviceEmail;

    // Appelée par le listener RabbitMQ
    @Override
    public void creerAlerte(AlerteEvent event) {
        // RabbitMQ peut livrer deux fois le même message : on ignore le doublon
        if (alerteRepository.existsByMesureId(event.getMesureId())) {
            log.warn("Alerte déjà enregistrée pour la mesure {}", event.getMesureId());
            return;
        }
        Alerte alerte = new Alerte();
        alerte.setMesureId(event.getMesureId());
        alerte.setBassinId(event.getBassinId());
        alerte.setBassinNom(event.getBassinNom());
        alerte.setFermeNom(event.getFermeNom());
        alerte.setEmailResponsable(event.getEmailResponsable());
        alerte.setMessage(event.getMessage());
        alerte.setDateMesure(event.getDateMesure());

        // L'alerte est enregistrée d'abord : elle n'est pas perdue si l'email échoue
        alerte = alerteRepository.save(alerte);
        alerte.setEmailEnvoye(serviceEmail.envoyer(alerte));
        alerteRepository.save(alerte);
        log.info("Alerte {} enregistrée, email envoyé : {}", alerte.getId(), alerte.isEmailEnvoye());
    }

    @Override
    public List<Alerte> getAllAlertes() {
        return alerteRepository.findAll();
    }

    @Override
    public List<Alerte> getAlertesNonTraitees() {
        return alerteRepository.findByTraiteeFalse();
    }

    @Override
    public Alerte marquerTraitee(int id) {
        Alerte alerte = alerteRepository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Alerte introuvable : " + id));
        alerte.setTraitee(true);
        return alerteRepository.save(alerte);
    }
}
