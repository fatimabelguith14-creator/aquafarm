-- Une ferme possede plusieurs bassins
CREATE TABLE ferme (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100) NOT NULL,
    localisation VARCHAR(100) NOT NULL,
    email_responsable VARCHAR(150) NOT NULL
);

CREATE TABLE bassin (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100) NOT NULL,
    type VARCHAR(50) NOT NULL,
    capacite_max INT NOT NULL,
    oxygene_min DOUBLE NOT NULL,
    temperature_max DOUBLE NOT NULL,
    ferme_id INT NOT NULL,
    CONSTRAINT fk_bassin_ferme FOREIGN KEY (ferme_id) REFERENCES ferme (id)
);
