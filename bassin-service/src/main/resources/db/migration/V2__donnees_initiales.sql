-- Donnees d'exemple pour la demonstration (seuils a titre d'illustration)
INSERT INTO ferme (nom, localisation, email_responsable) VALUES
('AquaFarm Monastir', 'Monastir', 'responsable.monastir@aquafarm.test'),
('AquaFarm Teboulba', 'Teboulba', 'responsable.teboulba@aquafarm.test');

INSERT INTO bassin (nom, type, capacite_max, oxygene_min, temperature_max, ferme_id) VALUES
('Cage A1', 'Cage en mer', 5000, 5.0, 28.0, 1),
('Cage A2', 'Cage en mer', 8000, 5.0, 28.0, 1),
('Bassin B1', 'Bassin a terre', 2000, 6.0, 26.0, 2);
