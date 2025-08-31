package com.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import com.model.LearnerModel;

public class LearnerDao {
    private String URL = "jdbc:mysql://localhost:3306/skilldonordb";
    private String USER = "root";
    private String PASS = "Deepaknagar@123";

    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    // Add Learner
    public void addLearner(LearnerModel l) throws Exception {
        Connection con = getConnection();
        String sql = "insert into learner (learner_id, name, email, phone, city) VALUES (?, ?, ?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setInt(1, l.getLearner_id());
        ps.setString(2, l.getName());
        ps.setString(3, l.getEmail());
        ps.setString(4, l.getPhone());
        ps.setString(5, l.getCity());
        ps.executeUpdate();

        System.out.println("Learner added successfully!");
    }

    // Get All Learners
    public List<LearnerModel> getAllLearners() throws Exception {
        Connection con = getConnection();
        String sql = "select * from learner";
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        List<LearnerModel> list = new ArrayList<>();
        while (rs.next()) {
            list.add(new LearnerModel(
                    rs.getInt("learner_id"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("phone"),
                    rs.getString("city")));
        }
        return list;
    }

    // Get Learner by ID
    public LearnerModel getLearnerById(int learnerId) throws Exception {
        Connection con = getConnection();
        String sql = "SELECT * FROM learner WHERE learner_id = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, learnerId);
        ResultSet rs = ps.executeQuery();

        LearnerModel l = null;
        if (rs.next()) {
            l = new LearnerModel(
                    rs.getInt("learner_id"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("phone"),
                    rs.getString("city"));
        }
        return l;
    }

    // Update Learner
    public void updateLearner(LearnerModel l) throws Exception {
        Connection con = getConnection();
        String sql = "UPDATE learner SET name=?, email=?, phone=?, city=? WHERE learner_id=?";
        PreparedStatement ps = con.prepareStatement(sql);

        ps.setString(1, l.getName());
        ps.setString(2, l.getEmail());
        ps.setString(3, l.getPhone());
        ps.setString(4, l.getCity());
        ps.setInt(5, l.getLearner_id());
        ps.executeUpdate();

        System.out.println("Learner updated successfully!");
    }

    // Delete Learner
    public void deleteLearner(int learnerId) throws Exception {
        Connection con = getConnection();
        String sql = "delete from learner WHERE learner_id=?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, learnerId);
        ps.executeUpdate();

        System.out.println("Learner deleted successfully!");
    }
}
