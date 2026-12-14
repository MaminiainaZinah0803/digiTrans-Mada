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
import com.zinah.model.Reservation;

@WebServlet("/ListeReservations")
public class ListeReservationsServlet extends HttpServlet {
	
	@Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
		throws ServletException, IOException{
	  try{
		Connection conn = DBConnection.getConnection();
		ReservationDAO dao = new ReservationDAO(conn);
		List<Reservation> liste = dao.listerToutesLesReservations();
		request.setAttribute("mesReservations", liste);
		request.getRequestDispatcher("/liste.jsp").forward(request, response);

	  }catch(Exception e){
		e.printStackTrace();
		response.getWriter().println("erreur lors de la récuperation des données: " + e.getMessage());
	}
	}	
}
