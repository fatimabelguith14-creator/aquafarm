CREATE TABLE alerte (
    id INT AUTO_INCREMENT PRIMARY KEY,
    -- UNIQUE : un message recu deux fois ne cree pas deux alertes
    mesure_id INT NOT NULL UNIQUE,
    bassin_id INT NOT NULL,
    bassin_nom VARCHAR(100) NOT NULL,
    ferme_nom VARCHAR(100) NOT NULL,
    email_responsable VARCHAR(150) NOT NULL,
    message VARCHAR(255) NOT NULL,
    date_mesure DATETIME NOT NULL,
    email_envoye BIT(1) NOT NULL,
    traitee BIT(1) NOT NULL
);
