package com.zinah.dao;

import com.zinah.model.Reservation;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import com.zinah.model.Trajet;
import com.zinah.model.Voiture;
import java.util.Map;
import java.util.HashMap;

public class ReservationDAO {
    private Connection connection;

    public ReservationDAO(Connection connection) {
        this.connection = connection;
    }

    public void ajouter(Reservation reservation) throws SQLException {
        String sql = "INSERT INTO reservations(nom, prenom, effectif, ville_depart, ville_destination, heure_depart, date_reservation) VALUES(?, ?, ?, ?, ?, ?, ?)";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, reservation.getNom());
            pstmt.setString(2, reservation.getPrenom());
            pstmt.setInt(3, reservation.getEffectif());
            pstmt.setString(4, reservation.getVilleDepart());
            pstmt.setString(5, reservation.getVilleDestination());
            pstmt.setString(6, reservation.getHeureDepart());
            pstmt.setObject(7, reservation.getDateReservation());
            pstmt.executeUpdate();
        }
    }

       public List<Reservation> listerToutesLesReservations() throws SQLException {
        List<Reservation> liste = new ArrayList<>();
        String sql = "SELECT * FROM reservations";
        try (PreparedStatement pstmt = connection.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                Reservation res = new Reservation(
                    rs.getString("nom"),
                    rs.getString("prenom"),
                    rs.getInt("effectif"),
                    rs.getString("ville_depart"),
                    rs.getString("ville_destination"),
                    rs.getString("heure_depart"),
                    rs.getObject("date_reservation", LocalDate.class)
                );
                res.setId(rs.getInt("id"));
                res.setVoitureId(rs.getObject("voiture_id") != null ? rs.getInt("voiture_id") : null);
                res.setPrixTotal(rs.getObject("prix_total") != null ? rs.getInt("prix_total") : null);
                
                liste.add(res);
            }
        }
        return liste;
    }

    public void modifier(Reservation reservation) throws SQLException {
        String sql = "UPDATE reservations SET nom = ?, prenom = ?, effectif = ?, ville_depart = ?, ville_destination = ?, heure_depart = ?, date_reservation = ? WHERE id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setString(1, reservation.getNom());
            pstmt.setString(2, reservation.getPrenom());
            pstmt.setInt(3, reservation.getEffectif());
            pstmt.setString(4, reservation.getVilleDepart());
            pstmt.setString(5, reservation.getVilleDestination());
            pstmt.setString(6, reservation.getHeureDepart());
            pstmt.setObject(7, reservation.getDateReservation());
            pstmt.setInt(8, reservation.getId());
            pstmt.executeUpdate();
        }
    }

        public Reservation trouverParId(int id) throws SQLException {
        String sql = "SELECT * FROM reservations WHERE id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Reservation res = new Reservation(
                        rs.getString("nom"),
                        rs.getString("prenom"),
                        rs.getInt("effectif"),
                        rs.getString("ville_depart"),
                        rs.getString("ville_destination"),
                        rs.getString("heure_depart"),
                        rs.getObject("date_reservation", LocalDate.class)
                    );
                    res.setId(rs.getInt("id"));
                    res.setVoitureId(rs.getObject("voiture_id") != null ? rs.getInt("voiture_id") : null);
                    res.setPrixTotal(rs.getObject("prix_total") != null ? rs.getInt("prix_total") : null);
                    
                    return res;
                }
            }
        }
        return null;
    }
        public void supprimer(int id) throws SQLException {
        String sql = "DELETE FROM reservations WHERE id = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        }
    }
       
    public List<Trajet> listerTousLesTrajets() throws SQLException {
        List<Trajet> liste = new ArrayList<>();
        String sql = "SELECT * FROM trajets";
        try (PreparedStatement pstmt = connection.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                Trajet trajet = new Trajet(
                    rs.getInt("id"),
                    rs.getString("ville_depart"),
                    rs.getString("ville_destination"),
                    rs.getInt("prix"),
                    rs.getString("duree")
                );
                liste.add(trajet);
            }
        }
        return liste;
    }

    
    public List<Voiture> listerToutesLesVoitures() throws SQLException {
        List<Voiture> liste = new ArrayList<>();
        String sql = "SELECT * FROM voitures";
        try (PreparedStatement pstmt = connection.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                Voiture voiture = new Voiture(
                    rs.getInt("id"),
                    rs.getInt("numero"),
                    rs.getInt("capacite")
                );
                liste.add(voiture);
            }
        }
        return liste;
    }
    
    public int getPlacesOccupees(int trajetId, String heureDepart) throws SQLException {
        String sql = "SELECT COALESCE(SUM(effectif), 0) as total FROM reservations WHERE trajet_id = ? AND heure_depart = ?";
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            pstmt.setInt(1, trajetId);
            pstmt.setString(2, heureDepart);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("total");
                }
            }
        }
        return 0;
    }
        // Statistique 1 : Nombre total de réservations
    public int getNombreTotalReservations() throws SQLException {
        String sql = "SELECT COUNT(*) as total FROM reservations";
        try (PreparedStatement pstmt = connection.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            if (rs.next()) {
                return rs.getInt("total");
            }
        }
        return 0;
    }

    // Statistique 2 : Recette totale en Ariary
    public int getRecetteTotale() throws SQLException {
        String sql = "SELECT COALESCE(SUM(prix_total), 0) as total FROM reservations";
        try (PreparedStatement pstmt = connection.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            if (rs.next()) {
                return rs.getInt("total");
            }
        }
        return 0;
    }

    // Statistique 3 : Nombre de passagers par trajet
    public List<Map<String, Object>> getStatistiquesParTrajet() throws SQLException {
        List<Map<String, Object>> statistiques = new ArrayList<>();
        String sql = "SELECT t.ville_depart, t.ville_destination, " +
                     "COUNT(r.id) as nb_reservations, " +
                     "COALESCE(SUM(r.effectif), 0) as nb_passagers, " +
                     "COALESCE(SUM(r.prix_total), 0) as recette " +
                     "FROM trajets t " +
                     "LEFT JOIN reservations r ON t.id = r.trajet_id " +
                     "GROUP BY t.id, t.ville_depart, t.ville_destination";
        
        try (PreparedStatement pstmt = connection.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                Map<String, Object> stat = new HashMap<>();
                stat.put("ville_depart", rs.getString("ville_depart"));
                stat.put("ville_destination", rs.getString("ville_destination"));
                stat.put("nb_reservations", rs.getInt("nb_reservations"));
                stat.put("nb_passagers", rs.getInt("nb_passagers"));
                stat.put("recette", rs.getInt("recette"));
                statistiques.add(stat);
            }
        }
        return statistiques;
    }
}

