package com.zinah.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.time.LocalDate;

import com.zinah.dao.DBConnection;
import com.zinah.dao.ReservationDAO;
import com.zinah.model.Reservation;

@WebServlet("/Reservation")
public class ReservationServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        try {
            
            String nom = request.getParameter("nom");
            String prenom = request.getParameter("prenom");
            int effectif = Integer.parseInt(request.getParameter("effectif"));
            int trajetId = Integer.parseInt(request.getParameter("trajet_id"));
            int voitureId = Integer.parseInt(request.getParameter("voiture_id"));
            String heureDepart = request.getParameter("heure_depart");
            LocalDate dateReservation = LocalDate.parse(request.getParameter("date_reservation"));
            
            
            Connection conn = DBConnection.getConnection();
            ReservationDAO dao = new ReservationDAO(conn);
            
            
            String sqlTrajet = "SELECT * FROM trajets WHERE id = ?";
            var pstmtTrajet = conn.prepareStatement(sqlTrajet);
            pstmtTrajet.setInt(1, trajetId);
            var rsTrajet = pstmtTrajet.executeQuery();
            
            String villeDepart = "";
            String villeDestination = "";
            int prix = 0;
            
            if (rsTrajet.next()) {
                villeDepart = rsTrajet.getString("ville_depart");
                villeDestination = rsTrajet.getString("ville_destination");
                prix = rsTrajet.getInt("prix");
            }
            rsTrajet.close();
            pstmtTrajet.close();
            
            
            Reservation reservation = new Reservation(
                nom, prenom, effectif, villeDepart, villeDestination, heureDepart, dateReservation
            );
            
            
            String sqlInsert = "INSERT INTO reservations(nom, prenom, effectif, ville_depart, ville_destination, heure_depart, date_reservation, trajet_id, voiture_id, prix_total) VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            var pstmt = conn.prepareStatement(sqlInsert);
            pstmt.setString(1, reservation.getNom());
            pstmt.setString(2, reservation.getPrenom());
            pstmt.setInt(3, reservation.getEffectif());
            pstmt.setString(4, reservation.getVilleDepart());
            pstmt.setString(5, reservation.getVilleDestination());
            pstmt.setString(6, reservation.getHeureDepart());
            pstmt.setObject(7, reservation.getDateReservation());
            pstmt.setInt(8, trajetId);
            pstmt.setInt(9, voitureId);
            pstmt.setInt(10, prix * effectif); // Prix total = prix unitaire × effectif
            pstmt.executeUpdate();
            pstmt.close();
            
            
                        
            String sqlLastId = "SELECT LAST_INSERT_ID() as id";
            var pstmtLastId = conn.prepareStatement(sqlLastId);
            var rsLastId = pstmtLastId.executeQuery();
            
            Reservation reservationComplete = null;
            if (rsLastId.next()) {
                int newId = rsLastId.getInt("id");
                reservationComplete = dao.trouverParId(newId);
            }
            rsLastId.close();
            pstmtLastId.close();
            
            
            request.setAttribute("reservation", reservationComplete);
            request.getRequestDispatcher("/confirmation.jsp").forward(request, response);
            
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Erreur lors de la réservation : " + e.getMessage());
        }
    }
}
