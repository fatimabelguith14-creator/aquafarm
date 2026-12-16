package com.aquafarm.lot.clients;

import com.aquafarm.lot.model.Bassin;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

// Communication synchrone : OpenFeign génère l'appel HTTP vers bassin-service.
// L'adresse du service est trouvée dans Eureka grâce à son nom.
@FeignClient(name = "bassin-service")
public interface BassinRestClient {

    @GetMapping("/api/bassin/{id}")
    Bassin getBassinById(@PathVariable("id") int id);
}
