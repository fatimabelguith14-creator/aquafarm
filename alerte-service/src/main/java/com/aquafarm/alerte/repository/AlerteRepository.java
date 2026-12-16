package com.aquafarm.alerte.repository;

import com.aquafarm.alerte.entity.Alerte;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AlerteRepository extends JpaRepository<Alerte, Integer> {
    boolean existsByMesureId(int mesureId);

    List<Alerte> findByTraiteeFalse();
}
