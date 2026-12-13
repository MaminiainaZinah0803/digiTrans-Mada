package com.zinah.dao;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class DBConnection{
	private static final String USER = "zinah_app";
	private static final String PASSWORD = "ZINAH";
	private static final String URL = "jdbc:mysql://127.0.0.1:3306/digitrans_mada?useSSL=false&serverTimezone=UTC";
	static{
		try{
			Class.forName("com.mysql.cj.jdbc.Driver");
		}catch (ClassNotFoundException e){
			e.printStackTrace();
		}
	}
	public static Connection getConnection() throws SQLException{
		return DriverManager.getConnection(URL, USER, PASSWORD);
	}
}
