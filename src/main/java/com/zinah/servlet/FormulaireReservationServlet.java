package com.zinah.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;
import java.util.List;

import com.zinah.dao.DBConnection;
import com.zinah.dao.ReservationDAO;
import com.zinah.model.Trajet;
import com.zinah.model.Voiture;

@WebServlet("/FormulaireReservation")
public class FormulaireReservationServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        try {
           
            Connection conn = DBConnection.getConnection();
            ReservationDAO dao = new ReservationDAO(conn);
            
            
            List<Trajet> trajets = dao.listerTousLesTrajets();
            List<Voiture> voitures = dao.listerToutesLesVoitures();
            
            
            request.setAttribute("trajets", trajets);
            request.setAttribute("voitures", voitures);
            
            
            request.getRequestDispatcher("/reservation.jsp").forward(request, response);
            
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Erreur : " + e.getMessage());
        }
    }
}
