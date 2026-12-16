package com.aquafarm.mesure.service;

import com.aquafarm.mesure.clients.BassinRestClient;
import com.aquafarm.mesure.config.RabbitConfig;
import com.aquafarm.mesure.entity.Mesure;
import com.aquafarm.mesure.event.AlerteEvent;
import com.aquafarm.mesure.model.Bassin;
import com.aquafarm.mesure.repository.MesureRepository;
import feign.FeignException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.AmqpException;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class ServiceMesure implements IServiceMesure {

    private final MesureRepository mesureRepository;
    private final BassinRestClient bassinRestClient;
    private final RabbitTemplate rabbitTemplate;

    @Override
    public List<Mesure> getAllMesures() {
        return mesureRepository.findAll();
    }

    @Override
    public List<Mesure> getMesuresByBassin(int bassinId) {
        return mesureRepository.findByBassinIdOrderByDateMesureDesc(bassinId);
    }

    @Override
    public Mesure getMesureById(int id) {
        return mesureRepository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Mesure introuvable : " + id));
    }

    @Override
    public Mesure addMesure(Mesure mesure) {
        verifierValeurs(mesure);

        // 1. Synchrone (OpenFeign) : les seuils du bassin sont nécessaires tout de suite
        Bassin bassin = chercherBassin(mesure.getBassinId());

        // 2. Comparaison avec les seuils
        String probleme = detecterProbleme(mesure, bassin);
        mesure.setId(null);
        mesure.setEnAlerte(probleme != null);
        mesure.setMessageAlerte(probleme);
        if (mesure.getDateMesure() == null) {
            mesure.setDateMesure(LocalDateTime.now().withNano(0));
        }
        Mesure enregistree = mesureRepository.save(mesure);

        // 3. Asynchrone (RabbitMQ) : on publie l'alerte sans attendre son traitement
        if (enregistree.isEnAlerte()) {
            publierAlerte(enregistree, bassin);
        }
        return enregistree;
    }

    @Override
    public void deleteMesure(int id) {
        mesureRepository.delete(getMesureById(id));
    }

    private void verifierValeurs(Mesure m) {
        if (m.getTemperature() == null || m.getOxygene() == null || m.getPh() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "temperature, oxygene et ph sont obligatoires");
        }
        if (m.getOxygene() < 0 || m.getPh() < 0 || m.getPh() > 14) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Valeurs impossibles : oxygene >= 0 et ph entre 0 et 14");
        }
    }

    // Retourne la description du problème, ou null si l'eau est correcte
    private String detecterProbleme(Mesure m, Bassin bassin) {
        List<String> problemes = new ArrayList<>();
        if (m.getOxygene() < bassin.getOxygeneMin()) {
            problemes.add("Oxygène trop bas : " + m.getOxygene()
                    + " mg/L (minimum " + bassin.getOxygeneMin() + ")");
        }
        if (m.getTemperature() > bassin.getTemperatureMax()) {
            problemes.add("Température trop élevée : " + m.getTemperature()
                    + " °C (maximum " + bassin.getTemperatureMax() + ")");
        }
        return problemes.isEmpty() ? null : String.join(" ; ", problemes);
    }

    private void publierAlerte(Mesure m, Bassin bassin) {
        AlerteEvent event = new AlerteEvent(m.getId(), bassin.getId(), bassin.getNom(),
                bassin.getFermeNom(), bassin.getEmailResponsable(),
                m.getMessageAlerte(), m.getDateMesure());
        try {
            rabbitTemplate.convertAndSend(
                    RabbitConfig.MESURES_EXCHANGE, RabbitConfig.ROUTING_KEY_ALERTE, event);
            log.info("Alerte publiée pour la mesure {}", m.getId());
        } catch (AmqpException e) {
            // RabbitMQ arrêté : la mesure reste enregistrée, mais cette alerte n'est pas envoyée
            log.error("Alerte non publiée pour la mesure {} : {}", m.getId(), e.getMessage());
        }
    }

    private Bassin chercherBassin(int bassinId) {
        try {
            return bassinRestClient.getBassinById(bassinId);
        } catch (FeignException.NotFound e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Bassin introuvable : " + bassinId);
        } catch (FeignException e) {
            throw new ResponseStatusException(HttpStatus.SERVICE_UNAVAILABLE,
                    "bassin-service est indisponible, réessayez plus tard");
        }
    }
}
