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
        
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        
        try {
            // 1. Récupérer les données du formulaire
            String nom = request.getParameter("nom");
            String prenom = request.getParameter("prenom");
            int effectif = Integer.parseInt(request.getParameter("effectif"));
            int trajetId = Integer.parseInt(request.getParameter("trajet_id"));
            String heureDepart = request.getParameter("heure_depart");
            LocalDate dateReservation = LocalDate.parse(request.getParameter("date_reservation"));
            
            // 2. Connexion et DAO
            Connection conn = DBConnection.getConnection();
            ReservationDAO dao = new ReservationDAO(conn);
            
            // 3. Récupérer les infos du trajet (villes + prix)
            String sqlTrajet = "SELECT * FROM trajets WHERE id = ?";
            var pstmtTrajet = conn.prepareStatement(sqlTrajet);
            pstmtTrajet.setInt(1, trajetId);
            var rsTrajet = pstmtTrajet.executeQuery();
            
            String villeDepart = "";
            String villeDestination = "";
            int prixUnitaire = 0;
            
            if (rsTrajet.next()) {
                villeDepart = rsTrajet.getString("ville_depart");
                villeDestination = rsTrajet.getString("ville_destination");
                prixUnitaire = rsTrajet.getInt("prix");
            }
            rsTrajet.close();
            pstmtTrajet.close();
            
            // 4. Vérifier les places disponibles
            int placesOccupees = dao.getPlacesOccupees(trajetId, heureDepart);
            int placesRestantes = 22 - placesOccupees;
            
            if (effectif > placesRestantes) {
                // Pas assez de places !
                response.setContentType("text/html;charset=UTF-8");
                response.getWriter().println("<html><body>");
                response.getWriter().println("<h1 style='color:red;'>❌ Aucune place disponible</h1>");
                response.getWriter().println("<p>Il ne reste que <strong>" + placesRestantes + "</strong> place(s) pour le départ à <strong>" + heureDepart + "</strong>.</p>");
                response.getWriter().println("<p>Vous demandez <strong>" + effectif + "</strong> place(s).</p>");
                response.getWriter().println("<p>Veuillez choisir une autre heure ou réduire votre effectif.</p>");
                response.getWriter().println("<a href='FormulaireReservation'>← Retour au formulaire</a>");
                response.getWriter().println("</body></html>");
                return;
            }
            
            // 5. Calculer automatiquement le numéro de voiture
            // Voiture n°1 = places 1-22, Voiture n°2 = places 23-44, etc.
            int nouveauTotal = placesOccupees + effectif;
            int numeroVoiture = ((nouveauTotal - 1) / 22) + 1;
            
            // 6. Récupérer l'ID de la voiture correspondante
            String sqlVoiture = "SELECT id FROM voitures WHERE numero = ?";
            var pstmtVoiture = conn.prepareStatement(sqlVoiture);
            pstmtVoiture.setInt(1, numeroVoiture);
            var rsVoiture = pstmtVoiture.executeQuery();
            
            int voitureId = 0;
            if (rsVoiture.next()) {
                voitureId = rsVoiture.getInt("id");
            }
            rsVoiture.close();
            pstmtVoiture.close();
            
            // 7. Calculer le prix total
            int prixTotal = effectif * prixUnitaire;
            
            // 8. Insérer la réservation
            String sqlInsert = "INSERT INTO reservations(nom, prenom, effectif, ville_depart, ville_destination, heure_depart, date_reservation, trajet_id, voiture_id, prix_total) VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            var pstmt = conn.prepareStatement(sqlInsert);
            pstmt.setString(1, nom);
            pstmt.setString(2, prenom);
            pstmt.setInt(3, effectif);
            pstmt.setString(4, villeDepart);
            pstmt.setString(5, villeDestination);
            pstmt.setString(6, heureDepart);
            pstmt.setObject(7, dateReservation);
            pstmt.setInt(8, trajetId);
            pstmt.setInt(9, voitureId);
            pstmt.setInt(10, prixTotal);
            pstmt.executeUpdate();
            pstmt.close();
            
            // 9. Récupérer la réservation complète pour la confirmation
            var pstmtLastId = conn.prepareStatement("SELECT LAST_INSERT_ID() as id");
            var rsLastId = pstmtLastId.executeQuery();
            
            Reservation reservationComplete = null;
            if (rsLastId.next()) {
                int newId = rsLastId.getInt("id");
                reservationComplete = dao.trouverParId(newId);
            }
            rsLastId.close();
            pstmtLastId.close();
            
            // 10. Afficher la page de confirmation
            request.setAttribute("reservation", reservationComplete);
            request.setAttribute("numeroVoiture", numeroVoiture);
            request.getRequestDispatcher("/confirmation.jsp").forward(request, response);
            
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Erreur lors de la réservation : " + e.getMessage());
        }
    }
}
