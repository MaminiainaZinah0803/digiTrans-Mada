CREATE DATABASE digitrans_mada;
USE digitrans_mada;
CREATE TABLE reservations(id INT AUTO_INCREMENT PRIMARY KEY, nom VARCHAR(100) NOT NULL, 
	prenom VARCHAR(150) NOT NULL, effectif INT NOT NULL, ville_depart VARCHAR(100) NOT NULL, ville_destination VARCHAR(100) NOT NULL,
	heure_depart VARCHAR(5) NOT NULL, date_reservation DATE NOT NULL);
-- données de test
INSERT INTO reservations(nom,prenom,effectif,ville_depart, ville_destination,heure_depart,date_reservation)
	 VALUES('RAKOTOARISON','Maminiaina zinah',2,'Ambatondrazaka','Antananarivo','08h','2026-10-12');
