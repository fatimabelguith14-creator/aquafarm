package com.aquafarm.bassin.service;

import com.aquafarm.bassin.dto.BassinDto;

import java.util.List;

// La couche métier reçoit et renvoie des DTO, jamais l'entité Bassin
public interface IServiceBassin {
    List<BassinDto> getAllBassins();
    List<BassinDto> getBassinsByFerme(int fermeId);
    BassinDto getBassinById(int id);
    BassinDto addBassin(BassinDto dto);
    BassinDto updateBassin(int id, BassinDto dto);
    void deleteBassin(int id);
}
