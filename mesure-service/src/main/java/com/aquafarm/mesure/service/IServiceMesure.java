package com.aquafarm.mesure.service;

import com.aquafarm.mesure.entity.Mesure;

import java.util.List;

public interface IServiceMesure {
    List<Mesure> getAllMesures();
    List<Mesure> getMesuresByBassin(int bassinId);
    Mesure getMesureById(int id);
    Mesure addMesure(Mesure mesure);
    void deleteMesure(int id);
}
