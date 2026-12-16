package com.aquafarm.alerte.service;

import com.aquafarm.alerte.entity.Alerte;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class ServiceEmail {

    private final JavaMailSender mailSender;

    // Retourne true si l'email est parti, false sinon
    public boolean envoyer(Alerte alerte) {
        SimpleMailMessage email = new SimpleMailMessage();
        email.setFrom("alertes@aquafarm.test");
        email.setTo(alerte.getEmailResponsable());
        email.setSubject("[AquaFarm] Alerte sur " + alerte.getBassinNom());
        email.setText("Bonjour,\n\n"
                + "Une mesure anormale a été relevée.\n\n"
                + "Ferme : " + alerte.getFermeNom() + "\n"
                + "Bassin : " + alerte.getBassinNom() + "\n"
                + "Date : " + alerte.getDateMesure() + "\n"
                + "Problème : " + alerte.getMessage() + "\n\n"
                + "Merci d'intervenir rapidement.\nAquaFarm");
        try {
            mailSender.send(email);
            return true;
        } catch (MailException e) {
            log.error("Email non envoyé : {}", e.getMessage());
            return false;
        }
    }
}
