CREATE TABLE mesure (
    id INT AUTO_INCREMENT PRIMARY KEY,
    temperature DOUBLE NOT NULL,
    oxygene DOUBLE NOT NULL,
    ph DOUBLE NOT NULL,
    date_mesure DATETIME NOT NULL,
    bassin_id INT NOT NULL,
    en_alerte BIT(1) NOT NULL,
    message_alerte VARCHAR(255)
);
