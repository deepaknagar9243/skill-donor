package com.dao;

import java.sql.*;
import java.util.ArrayList;
import com.model.DonorModel;
import java.util.*;

public class DonorDao {

	private String URL = "jdbc:mysql://localhost:3306/skilldonordb";
	private String USER = "root";
	private String PASS = "Deepaknagar@123";

	public Connection getConnection() throws SQLException {
		return DriverManager.getConnection(URL, USER, PASS);
	}

	// insert Donor

	public void addDonor(DonorModel d) throws Exception {
		String query = "insert into donor(donor_id, name, email, phone, city, higher_qualification) VALUES (?, ?, ?, ?, ?, ?)";
		Connection con = getConnection();
		PreparedStatement ps = con.prepareStatement(query);
		ps.setInt(1, d.getDonor_id());
		ps.setString(2, d.getName());
		ps.setString(3, d.getEmail());
		ps.setString(4, d.getPhone());
		ps.setString(5, d.getCity());
		ps.setString(6, d.getHigher_qualification());
		ps.executeUpdate();
	}

	
	// Display All Donor

	public ArrayList<DonorModel> getAllDonors() throws Exception {
		String query = "select * from donor";
		Connection con = getConnection();
		PreparedStatement ps = con.prepareStatement(query);
		ResultSet rs = ps.executeQuery();
		ArrayList<DonorModel> list = new ArrayList<DonorModel>();

		while (rs.next()) {
			int donor_id1 = rs.getInt(1);
			String name = rs.getString(2);
			String email = rs.getString(3);
			String phone = rs.getString(4);
			String city = rs.getString(5);
			String higherQualification = rs.getString(6);
			DonorModel dm1 = new DonorModel(donor_id1, name, email, phone, city, higherQualification);
			list.add(dm1);
			
		}
		return list;
	}
	

	// Display a Donor By ID

	public List<DonorModel> getDonor(int donor_id) throws Exception {
		String query = "SELECT * FROM donor WHERE donor_id=?";
		Connection con = getConnection();

		PreparedStatement ps = con.prepareStatement(query);
		ps.setInt(1, donor_id);

		ResultSet rs = ps.executeQuery();
		List<DonorModel> list1 = new ArrayList<DonorModel>();
		while (rs.next()) {
			int donor_id1 = rs.getInt(1);
			String name = rs.getString(2);
			String email = rs.getString(3);
			String phone = rs.getString(4);
			String city = rs.getString(5);
			String higherQualification = rs.getString(6);
			DonorModel dm = new DonorModel(donor_id1, name, email, phone, city, higherQualification);
			list1.add(dm);

		}
		return list1;
	}

	
	// display donors by Qualification
	public List<DonorModel> getDonorByH(String higher_qualification) throws Exception {
		String query = "SELECT * FROM donor WHERE higher_qualification=?";
		Connection con = getConnection();

		PreparedStatement ps = con.prepareStatement(query);
		ps.setString(1, higher_qualification);

		ResultSet rs = ps.executeQuery();
		List<DonorModel> list1 = new ArrayList<DonorModel>();
		while (rs.next()) {
			int donor_id1 = rs.getInt(1);
			String name = rs.getString(2);
			String email = rs.getString(3);
			String phone = rs.getString(4);
			String city = rs.getString(5);
			String higherQualification = rs.getString(6);
			DonorModel dm = new DonorModel(donor_id1, name, email, phone, city, higherQualification);
			list1.add(dm);

		}
		return list1;
	}

	
	

	
	
	
	
	// Delete by id

	public void deleteDonor(int donor_id) throws Exception {
		String query = "delete FROM donor WHERE donor_id=?";
		Connection con = getConnection();

		PreparedStatement ps = con.prepareStatement(query);
		ps.setInt(1, donor_id);
		ps.executeUpdate();
	}
	
	
	
	//group By
	public Map<String, Integer> getDonorCountByQualification() throws Exception {
	    Map<String, Integer> result = new HashMap<>();
	    String query = "SELECT higher_qualification, COUNT(*) AS total  FROM donor GROUP BY higher_qualification";
	    
	    try (Connection conn = getConnection();
	         PreparedStatement ps = conn.prepareStatement(query);
	         ResultSet rs = ps.executeQuery()) {
	        
	        while (rs.next()) {
	            String qualification = rs.getString("higher_qualification");
	            int count = rs.getInt("total");
	            result.put(qualification, count);
	        }
	    }
	    return result;
	}
	
	public Map<String, Integer> getDonorCountByCity() throws Exception {
	    Map<String, Integer> cityCountMap = new HashMap<>();
	    String query = "SELECT city, COUNT(*) as total FROM donor GROUP BY city";

	    try (Connection con = getConnection();
	         PreparedStatement ps = con.prepareStatement(query);
	         ResultSet rs = ps.executeQuery()) {

	        while (rs.next()) {
	            String city = rs.getString("city");
	            int count = rs.getInt("total");
	            cityCountMap.put(city, count);
	        }
	    }
	    return cityCountMap;
	}
	
	
	//update phone 
	
	public void updateDonorPhoneById(int donorId, String newPhone) throws Exception {
        String query = "update donor SET phone = ? WHERE donor_id = ?";
        try (Connection con = getConnection();
             PreparedStatement pst = con.prepareStatement(query)) {

            pst.setString(1, newPhone);
            pst.setInt(2, donorId);

            int rows = pst.executeUpdate();
            if (rows > 0) {
                System.out.println("  Phone number updated successfully.");
            } else {
                System.out.println(" No donor found with the given ID.");
            }
        }
    }
	
	
	
	// update Donor  by id

		public void updateDonor(DonorModel d) throws Exception {
			String query = "update donor Set name=?, email=?, phone=?, city=?, higher_qualification=? WHERE donor_id=?";
			Connection con = getConnection();
			PreparedStatement ps = con.prepareStatement(query);
			ps.setString(1, d.getName());
			ps.setString(2, d.getEmail());
			ps.setString(3, d.getPhone());
			ps.setString(4, d.getCity());
			ps.setString(5, d.getHigher_qualification());
			ps.setInt(6, d.getDonor_id());
			ps.executeUpdate();
		}

}



