package com.aquafarm.lot.service;

import com.aquafarm.lot.entity.LotPoisson;

import java.util.List;

public interface IServiceLot {
    List<LotPoisson> getAllLots();
    List<LotPoisson> getLotsByBassin(int bassinId);
    LotPoisson getLotById(int id);
    LotPoisson addLot(LotPoisson lot);
    LotPoisson updateLot(int id, LotPoisson lot);
    void deleteLot(int id);
}
