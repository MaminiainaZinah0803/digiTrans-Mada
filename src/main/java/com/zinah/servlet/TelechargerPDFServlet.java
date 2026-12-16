package com.zinah.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.OutputStream;
import java.sql.Connection;

import com.zinah.dao.DBConnection;
import com.zinah.dao.ReservationDAO;
import com.zinah.model.Reservation;
import com.zinah.utils.GenerateurPDF;

@WebServlet("/TelechargerPDF")
public class TelechargerPDFServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        try {
            int id = Integer.parseInt(request.getParameter("id"));
            
            Connection conn = DBConnection.getConnection();
            ReservationDAO dao = new ReservationDAO(conn);
            Reservation reservation = dao.trouverParId(id);
            
            if (reservation == null) {
                response.getWriter().println("Reservation introuvable.");
                return;
            }
            
            byte[] pdfBytes = GenerateurPDF.genererTicket(reservation);
            
            response.setContentType("application/pdf");
            response.setHeader("Content-Disposition", "attachment; filename=\"ticket_" + id + ".pdf\"");
            response.setContentLength(pdfBytes.length);
            
            OutputStream out = response.getOutputStream();
            out.write(pdfBytes);
            out.close();
            
        } catch (Exception e) {
            e.printStackTrace();
            response.getWriter().println("Erreur lors de la generation du PDF : " + e.getMessage());
        }
    }
}
