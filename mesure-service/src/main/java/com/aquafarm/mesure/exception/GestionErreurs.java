package com.aquafarm.mesure.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;

// Transforme les erreurs en réponse JSON claire : {"erreur": "..."}
@RestControllerAdvice
public class GestionErreurs {

    // Erreurs métier (404, 409...)
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<Map<String, String>> gerer(ResponseStatusException e) {
        return ResponseEntity.status(e.getStatusCode())
                .body(Map.of("erreur", String.valueOf(e.getReason())));
    }

    // JSON illisible : on renvoie la raison exacte au lieu d'un 400 sans explication
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<Map<String, String>> gererJsonInvalide(HttpMessageNotReadableException e) {
        return ResponseEntity.badRequest()
                .body(Map.of("erreur", "JSON invalide : " + e.getMostSpecificCause().getMessage()));
    }
}
