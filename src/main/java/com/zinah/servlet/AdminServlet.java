package com.zinah.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.util.List;
import java.util.Map;

import com.zinah.dao.DBConnection;
import com.zinah.dao.ReservationDAO;
import com.zinah.model.Reservation;

@WebServlet("/Admin")
public class AdminServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        try {
            //  Récupérer la connexion et créer le DAO
            Connection conn = DBConnection.getConnection();
            ReservationDAO dao = new ReservationDAO(conn);
            
            //  Récupérer les statistiques
            int nbReservations = dao.getNombreTotalReservations();
            int recetteTotale = dao.getRecetteTotale();
            List<Map<String, Object>> statsParTrajet = dao.getStatistiquesParTrajet();
            
            //  Récupérer toutes les réservations
            List<Reservation> toutesReservations = dao.listerToutesLesReservations();
            
            //  Envoyer les données à la page JSP
            request.setAttribute("nbReservations", nbReservations);
            request.setAttribute("recetteTotale", recetteTotale);
            request.setAttribute("statsParTrajet", statsParTrajet);
            request.setAttribute("toutesReservations", toutesReservations);
            
            //  Transférer vers la page admin.jsp
            request.getRequestDispatcher("/admin.jsp").forward(request, response);
            
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Erreur lors du chargement du tableau de bord : " + e.getMessage());
        }
    }
}
