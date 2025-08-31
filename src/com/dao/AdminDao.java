package com.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import com.model.AdminModel;

public class AdminDao {
	private String URL = "jdbc:mysql://localhost:3306/skilldonordb";
	private String USER = "root";
	private String PASS = "Deepaknagar@123";

	public Connection getConnection() throws SQLException {
		return DriverManager.getConnection(URL, USER, PASS);
	}

	
	
	
	
	 public boolean registerAdmin(AdminModel admin) throws Exception {
	        Connection con = getConnection();
	        String query = "INSERT INTO admin(username, password) VALUES(?, ?)";
	        PreparedStatement ps = con.prepareStatement(query);
	        ps.setString(1, admin.getUsername());
	        ps.setString(2, admin.getPassword());
	        int rows = ps.executeUpdate();
	       
	        return rows > 0;
	    }
	 
	 
	 
	//login
	
	public boolean login(String username, String password) throws Exception {
		Connection con = getConnection();
		String sql = "select * from admin WHERE username=? AND password=?";
		PreparedStatement ps = con.prepareStatement(sql);
		ps.setString(1, username);
		ps.setString(2, password);
		ResultSet rs = ps.executeQuery();
		return rs.next();
	}
}