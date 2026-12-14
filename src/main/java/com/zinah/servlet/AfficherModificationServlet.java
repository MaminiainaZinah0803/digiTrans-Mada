package com.zinah.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Connection;

import com.zinah.dao.DBConnection;
import com.zinah.dao.ReservationDAO;
import com.zinah.model.Reservation;

@WebServlet("/AfficherModification")
public class AfficherModificationServlet extends HttpServlet {
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
		throws ServletException, IOException {
	  try {
		int id = Integer.parseInt(request.getParameter("id"));
		Connection conn = DBConnection.getConnection();
		ReservationDAO dao = new ReservationDAO(conn);
		Reservation reservation = dao.trouverParId(id);
		request.setAttribute("reservation", reservation);
		request.getRequestDispatcher("/modifier.jsp").forward(request, response);

	}catch (Exception e){
		e.printStackTrace();
		response.getWriter().println("Erreur: " + e.getMessage());
		}
	}
}
