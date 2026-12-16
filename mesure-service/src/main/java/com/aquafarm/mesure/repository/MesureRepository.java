package com.aquafarm.mesure.repository;

import com.aquafarm.mesure.entity.Mesure;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MesureRepository extends JpaRepository<Mesure, Integer> {
    // Les mesures les plus récentes en premier
    List<Mesure> findByBassinIdOrderByDateMesureDesc(int bassinId);
}
