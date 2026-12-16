package com.aquafarm.bassin.repository;

import com.aquafarm.bassin.entity.Bassin;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BassinRepository extends JpaRepository<Bassin, Integer> {
    // Requêtes générées par Spring Data à partir du nom de la méthode
    List<Bassin> findByFermeId(int fermeId);

    boolean existsByFermeId(int fermeId);
}
