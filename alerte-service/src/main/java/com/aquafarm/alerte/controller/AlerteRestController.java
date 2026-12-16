package com.aquafarm.alerte.controller;

import com.aquafarm.alerte.entity.Alerte;
import com.aquafarm.alerte.service.IServiceAlerte;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// Pas de POST : les alertes sont créées uniquement par les messages RabbitMQ
@RestController
@RequestMapping("/api/alerte")
@RequiredArgsConstructor
public class AlerteRestController {

    private final IServiceAlerte serviceAlerte;

    @GetMapping("/all")
    public List<Alerte> getAll() {
        return serviceAlerte.getAllAlertes();
    }

    @GetMapping("/non-traitees")
    public List<Alerte> getNonTraitees() {
        return serviceAlerte.getAlertesNonTraitees();
    }

    @PutMapping("/{id}/traiter")
    public Alerte traiter(@PathVariable int id) {
        return serviceAlerte.marquerTraitee(id);
    }
}
