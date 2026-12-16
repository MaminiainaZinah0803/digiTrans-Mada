
USE digitrans_mada;


CREATE TABLE IF NOT EXISTS trajets (
    id INT AUTO_INCREMENT PRIMARY KEY,
    ville_depart VARCHAR(50) NOT NULL,
    ville_destination VARCHAR(50) NOT NULL,
    prix INT NOT NULL,
    duree VARCHAR(20) NOT NULL,
    UNIQUE(ville_depart, ville_destination)
);


INSERT INTO trajets (ville_depart, ville_destination, prix, duree) VALUES
('Ambatondrazaka', 'Antananarivo', 25000, '8 heures'),
('Ambatondrazaka', 'Toamasina', 40000, '12 heures'),
('Ambatondrazaka', 'Majunga', 80000, '30 heures'),
('Antananarivo', 'Toamasina', 35000, '10 heures'),
('Antananarivo', 'Majunga', 45000, '25 heures'),
('Toamasina', 'Majunga', 100000, '35 heures');


CREATE TABLE IF NOT EXISTS voitures (
    id INT AUTO_INCREMENT PRIMARY KEY,
    numero INT NOT NULL UNIQUE,
    capacite INT NOT NULL DEFAULT 22
);


INSERT INTO voitures (numero, capacite) VALUES
(1, 22), (2, 22), (3, 22), (4, 22), (5, 22),
(6, 22), (7, 22), (8, 22), (9, 22), (10, 22),
(11, 22), (12, 22), (13, 22), (14, 22), (15, 22);


ALTER TABLE reservations 
ADD COLUMN trajet_id INT,
ADD COLUMN voiture_id INT,
ADD COLUMN prix_total INT,
ADD FOREIGN KEY (trajet_id) REFERENCES trajets(id),
ADD FOREIGN KEY (voiture_id) REFERENCES voitures(id);


SHOW TABLES;
SELECT * FROM trajets;
SELECT * FROM voitures;
