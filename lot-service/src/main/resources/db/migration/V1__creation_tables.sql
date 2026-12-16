-- bassin_id reference un bassin gere par bassin-service (autre base) :
-- pas de cle etrangere possible, l'existence est verifiee avec OpenFeign
CREATE TABLE lot_poisson (
    id INT AUTO_INCREMENT PRIMARY KEY,
    espece VARCHAR(50) NOT NULL,
    nombre INT NOT NULL,
    poids_moyen DOUBLE NOT NULL,
    date_mise_en_charge DATE NOT NULL,
    bassin_id INT NOT NULL
);
