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

@WebServlet("/ModifierReservation")
public class ModifierReservationServlet extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
		throws ServletException, IOException {
	  try {
		int id = Integer.parseInt(request.getParameter("id"));
		String nom = request.getParameter("prenom");
		String prenom = request.getParameter("prenom");
		int effectif = Integer.parseInt(request.getParameter("effectif"));
		String villeDepart = request.getParameter("ville_depart");
		String villeDestination = request.getParameter("ville_destination");
		String heureDepart = request.getParameter("heure_depart");
		LocalDate dateReservation = LocalDate.parse(request.getParameter("date_reservation"));

		Reservation reservation = new Reservation(nom, prenom, effectif, villeDepart, villeDestination, heureDepart, dateReservation);
		reservation.setId(id);

		Connection conn = DBConnection.getConnection();
		ReservationDAO dao = new ReservationDAO(conn);
		dao.modifier(reservation);

		response.sendRedirect("ListeReservations");
	}catch (Exception e) {
		e.printStackTrace();
		response.getWriter().println("Erreur lors de la modification : " + e.getMessage());
		}
		}
}
