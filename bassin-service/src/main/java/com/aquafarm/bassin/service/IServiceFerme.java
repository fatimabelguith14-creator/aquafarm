package com.aquafarm.bassin.service;

import com.aquafarm.bassin.entity.Ferme;

import java.util.List;

public interface IServiceFerme {
    List<Ferme> getAllFermes();
    Ferme getFermeById(int id);
    Ferme addFerme(Ferme ferme);
    Ferme updateFerme(int id, Ferme ferme);
    void deleteFerme(int id);
}
