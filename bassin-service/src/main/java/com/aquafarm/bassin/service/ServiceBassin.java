package com.aquafarm.bassin.service;

import com.aquafarm.bassin.dto.BassinDto;
import com.aquafarm.bassin.entity.Bassin;
import com.aquafarm.bassin.entity.Ferme;
import com.aquafarm.bassin.mapper.BassinMapper;
import com.aquafarm.bassin.repository.BassinRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ServiceBassin implements IServiceBassin {

    private final BassinRepository bassinRepository;
    private final IServiceFerme serviceFerme;
    private final BassinMapper bassinMapper;

    @Override
    public List<BassinDto> getAllBassins() {
        return bassinRepository.findAll().stream().map(bassinMapper::toDto).toList();
    }

    @Override
    public List<BassinDto> getBassinsByFerme(int fermeId) {
        serviceFerme.getFermeById(fermeId); // erreur 404 si la ferme n'existe pas
        return bassinRepository.findByFermeId(fermeId).stream().map(bassinMapper::toDto).toList();
    }

    @Override
    public BassinDto getBassinById(int id) {
        return bassinMapper.toDto(chercherBassin(id));
    }

    @Override
    public BassinDto addBassin(BassinDto dto) {
        return enregistrer(dto, new Bassin());
    }

    @Override
    public BassinDto updateBassin(int id, BassinDto dto) {
        return enregistrer(dto, chercherBassin(id));
    }

    @Override
    public void deleteBassin(int id) {
        bassinRepository.delete(chercherBassin(id));
    }

    // Partie commune à l'ajout et à la modification
    private BassinDto enregistrer(BassinDto dto, Bassin bassin) {
        if (dto.getCapaciteMax() <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "La capacité du bassin doit être positive");
        }
        Ferme ferme = serviceFerme.getFermeById(dto.getFermeId());
        bassinMapper.copierDansEntite(dto, bassin, ferme);
        return bassinMapper.toDto(bassinRepository.save(bassin));
    }

    private Bassin chercherBassin(int id) {
        return bassinRepository.findById(id).orElseThrow(() ->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Bassin introuvable : " + id));
    }
}
