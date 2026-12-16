package com.aquafarm.bassin.controller;

import com.aquafarm.bassin.dto.BassinDto;
import com.aquafarm.bassin.service.IServiceBassin;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/bassin")
@RequiredArgsConstructor
public class BassinRestController {

    private final IServiceBassin serviceBassin;

    @GetMapping("/all")
    public List<BassinDto> getAll() {
        return serviceBassin.getAllBassins();
    }

    // Appelée aussi par lot-service et mesure-service avec OpenFeign
    @GetMapping("/{id}")
    public BassinDto getById(@PathVariable int id) {
        return serviceBassin.getBassinById(id);
    }

    @GetMapping("/ferme/{fermeId}")
    public List<BassinDto> getByFerme(@PathVariable int fermeId) {
        return serviceBassin.getBassinsByFerme(fermeId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BassinDto add(@RequestBody BassinDto dto) {
        return serviceBassin.addBassin(dto);
    }

    @PutMapping("/{id}")
    public BassinDto update(@PathVariable int id, @RequestBody BassinDto dto) {
        return serviceBassin.updateBassin(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable int id) {
        serviceBassin.deleteBassin(id);
    }
}
