# AquaFarm

Application microservice de suivi de ferme aquacole. Elle gère les fermes, les bassins et les lots de poissons, enregistre les mesures de qualité de l'eau et prévient le responsable par email quand un seuil est dépassé.

Mini-projet Spring Boot, 5ème année GL, EPI Sousse, 2026/2027.

## Microservices

| Service | Port | Rôle |
|---|---|---|
| config-service | 9999 | Configuration centralisée |
| discovery-service | 8761 | Annuaire Eureka |
| gateway-service | 8888 | Routage dynamique et sécurité JWT |
| bassin-service | 8081 | Fermes et bassins (Flyway, DTO) |
| lot-service | 8082 | Lots de poissons (OpenFeign vers bassin-service) |
| mesure-service | 8083 | Mesures de l'eau (OpenFeign, producteur RabbitMQ) |
| alerte-service | 8084 | Alertes (consommateur RabbitMQ, envoi d'email) |

## Technologies

Java 17, Spring Boot 4.2.0, Spring Cloud 2026.0.0, MySQL, Flyway, RabbitMQ, Keycloak, Swagger, Docker.

## Démarrage

1. Démarrer MySQL sur le port 3307 (utilisateur `root`, sans mot de passe). Les bases sont créées automatiquement.
2. Démarrer les conteneurs, depuis la racine du projet (PowerShell) :

```powershell
docker run -d --name rabbitmq -p 5672:5672 -p 15672:15672 rabbitmq:3-management
docker run -d --name mailpit -p 1025:1025 -p 8025:8025 axllent/mailpit
docker run -d --name keycloak -p 8180:8080 -e KC_BOOTSTRAP_ADMIN_USERNAME=admin -e KC_BOOTSTRAP_ADMIN_PASSWORD=admin -v "${PWD}\keycloak:/opt/keycloak/data/import" quay.io/keycloak/keycloak:latest start-dev --import-realm
```

3. Lancer les services dans cet ordre : config, discovery, bassin, lot, alerte, mesure, gateway.

## Test

Importer `postman/AquaFarm.postman_collection.json` dans Postman et lancer les requêtes dans l'ordre.

| Utilisateur de démonstration | Mot de passe | Rôle |
|---|---|---|
| admin.ferme | admin.ferme123 | ADMIN |
| technicien | technicien123 | TECHNICIEN |

Ces comptes servent uniquement à la démonstration locale.

- Emails envoyés : http://localhost:8025
- RabbitMQ : http://localhost:15672 (guest / guest)
- Swagger : http://localhost:8081/swagger-ui/index.html (et ports 8082 à 8084)
