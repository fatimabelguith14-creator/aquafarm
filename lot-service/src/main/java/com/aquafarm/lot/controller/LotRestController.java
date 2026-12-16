package com.aquafarm.lot.controller;

import com.aquafarm.lot.entity.LotPoisson;
import com.aquafarm.lot.service.IServiceLot;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lot")
@RequiredArgsConstructor
public class LotRestController {

    private final IServiceLot serviceLot;

    @GetMapping("/all")
    public List<LotPoisson> getAll() {
        return serviceLot.getAllLots();
    }

    @GetMapping("/{id}")
    public LotPoisson getById(@PathVariable int id) {
        return serviceLot.getLotById(id);
    }

    @GetMapping("/bassin/{bassinId}")
    public List<LotPoisson> getByBassin(@PathVariable int bassinId) {
        return serviceLot.getLotsByBassin(bassinId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LotPoisson add(@RequestBody LotPoisson lot) {
        return serviceLot.addLot(lot);
    }

    @PutMapping("/{id}")
    public LotPoisson update(@PathVariable int id, @RequestBody LotPoisson lot) {
        return serviceLot.updateLot(id, lot);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable int id) {
        serviceLot.deleteLot(id);
    }
}
