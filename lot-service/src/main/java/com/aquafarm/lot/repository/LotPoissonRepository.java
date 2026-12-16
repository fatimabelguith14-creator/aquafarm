package com.aquafarm.lot.repository;

import com.aquafarm.lot.entity.LotPoisson;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LotPoissonRepository extends JpaRepository<LotPoisson, Integer> {
    List<LotPoisson> findByBassinId(int bassinId);
}
