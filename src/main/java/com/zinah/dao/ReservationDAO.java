package com.zinah.dao;
import com.zinah.model.Reservation;
import java.sql.SQLException;
import java.sql.Connection;
import java.sql.PreparedStatement;
public class ReservationDAO{
	private Connection connection;
	public ReservationDAO(Connection connection){
		this.connection = connection;
	}
	public void ajouter(Reservation reservation) throws SQLException{
		String sql = "INSERT INTO reservations(nom, prenom, effectif, ville_depart, ville_destination, heure_depart, date_reservation) VALUES(?, ?, ?, ?, ?, ?, ?)";
	try(PreparedStatement pstmt = connection.prepareStatement(sql)){
		pstmt.setString(1, reservation.getNom());
		pstmt.setString(2, reservation.getPrenom());
		pstmt.setInt(3, reservation.getEffectif());
		pstmt.setString(4, reservation.getVilleDepart());
		pstmt.setString(5, reservation.getVilleDestination());
		pstmt.setString(6, reservation.getHeureDepart());
		pstmt.setObject(7, reservation.getDateReservation());
		int insertion = pstmt.executeUpdate();
	}catch (SQLException e){
		System.out.println("Erreur SQL : " + e.getMessage());
	}

		
	}
}
