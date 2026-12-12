package com.zinah.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.time.LocalDate;
import com.zinah.dao.DBConnection;
import java.sql.Connection;
import com.zinah.model.Reservation;
import com.zinah.dao.ReservationDAO;

@WebServlet("/ReservationServlet")
public class ReservationServlet extends HttpServlet{
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
		throws ServletException, IOException{
		String nom = request.getParameter("nom");
		String prenom = request.getParameter("prenom");
		int effectif = Integer.parseInt(request.getParameter("effectif"));
		String villeDepart = request.getParameter("ville_depart");
		String villeDestination = request.getParameter("ville_destination");
		String heureDepart = request.getParameter("heure_depart");
		LocalDate date = LocalDate.parse(request.getParameter("date_reservation"));
		Reservation maReservation = new Reservation(nom, prenom, effectif, villeDepart, villeDestination, heureDepart, date);
		try{
			Connection conn = DBConnection.getConnection();
			ReservationDAO dao =new ReservationDAO(conn);
			dao.ajouter(maReservation);
			response.getWriter().println("Réservation enregistrée avec succès !");
		}catch (Exception e){
			e.printStackTrace();
			response.getWriter().println("Erreur lors de la réservation : " + e.getMessage());
		}
	}
}

