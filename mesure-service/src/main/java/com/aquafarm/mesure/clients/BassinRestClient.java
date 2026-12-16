package com.aquafarm.mesure.clients;

import com.aquafarm.mesure.model.Bassin;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

// Communication synchrone : récupère les seuils du bassin
@FeignClient(name = "bassin-service")
public interface BassinRestClient {

    @GetMapping("/api/bassin/{id}")
    Bassin getBassinById(@PathVariable("id") int id);
}
