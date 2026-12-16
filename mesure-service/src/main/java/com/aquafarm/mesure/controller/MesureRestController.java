package com.aquafarm.mesure.controller;

import com.aquafarm.mesure.entity.Mesure;
import com.aquafarm.mesure.service.IServiceMesure;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/mesure")
@RequiredArgsConstructor
public class MesureRestController {

    private final IServiceMesure serviceMesure;

    @GetMapping("/all")
    public List<Mesure> getAll() {
        return serviceMesure.getAllMesures();
    }

    @GetMapping("/{id}")
    public Mesure getById(@PathVariable int id) {
        return serviceMesure.getMesureById(id);
    }

    @GetMapping("/bassin/{bassinId}")
    public List<Mesure> getByBassin(@PathVariable int bassinId) {
        return serviceMesure.getMesuresByBassin(bassinId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mesure add(@RequestBody Mesure mesure) {
        return serviceMesure.addMesure(mesure);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable int id) {
        serviceMesure.deleteMesure(id);
    }
}
