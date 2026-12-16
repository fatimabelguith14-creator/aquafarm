package com.aquafarm.alerte.service;

import com.aquafarm.alerte.entity.Alerte;
import com.aquafarm.alerte.event.AlerteEvent;

import java.util.List;

public interface IServiceAlerte {
    void creerAlerte(AlerteEvent event);
    List<Alerte> getAllAlertes();
    List<Alerte> getAlertesNonTraitees();
    Alerte marquerTraitee(int id);
}
