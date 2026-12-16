package com.aquafarm.bassin.controller;

import com.aquafarm.bassin.entity.Ferme;
import com.aquafarm.bassin.service.IServiceFerme;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/ferme")
@RequiredArgsConstructor
public class FermeRestController {

    private final IServiceFerme serviceFerme;

    @GetMapping("/all")
    public List<Ferme> getAll() {
        return serviceFerme.getAllFermes();
    }

    @GetMapping("/{id}")
    public Ferme getById(@PathVariable int id) {
        return serviceFerme.getFermeById(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Ferme add(@RequestBody Ferme ferme) {
        return serviceFerme.addFerme(ferme);
    }

    @PutMapping("/{id}")
    public Ferme update(@PathVariable int id, @RequestBody Ferme ferme) {
        return serviceFerme.updateFerme(id, ferme);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable int id) {
        serviceFerme.deleteFerme(id);
    }
}
