package com.dao;

import java.sql.*;
import java.util.ArrayList;
import com.model.SkillModel;

public class SkillDao {
    private String URL = "jdbc:mysql://localhost:3306/skilldonordb";
    private String USER = "root";
    private String PASS = "Deepaknagar@123";

    public SkillDao() throws Exception {
        Class.forName("com.mysql.cj.jdbc.Driver"); // Load the driver
    }

    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }

    // Add Skill
    public void addSkill(SkillModel skill) throws Exception {
        Connection con = getConnection();
        String sql = "insert into skills(donor_id, learner_id, skill_name) VALUES (?, ?, ?)";
        PreparedStatement ps = con.prepareStatement(sql);
        
        ps.setInt(1, skill.getDonor_id());    
        ps.setInt(2, skill.getLearner_id());
        ps.setString(3, skill.getSkill_name());

        ps.executeUpdate();
        System.out.println(" Skill added successfully!");
    }

    //  Get All Skills
    public ArrayList<SkillModel> getAllSkills() throws Exception {
        Connection con = getConnection();
        String sql = "SELECT * FROM skills";
        PreparedStatement ps = con.prepareStatement(sql);
        ResultSet rs = ps.executeQuery();

        ArrayList<SkillModel> list = new ArrayList<>();
        while (rs.next()) {
            int skill_id = rs.getInt("skill_id");
            int donor_id = rs.getInt("donor_id");
            int learner_id = rs.getInt("learner_id");
            String skill_name = rs.getString("skill_name");

            SkillModel sm = new SkillModel(skill_id, skill_name, donor_id, learner_id);
            list.add(sm);
        }
        return list;
    }

    // Delete Skill
    
    public void deleteSkill(int skillId) throws Exception {
        Connection con = getConnection();
        PreparedStatement ps = con.prepareStatement("delete from skills where skill_id = ?");
        ps.setInt(1, skillId);
        int i = ps.executeUpdate();

        if (i > 0) {
            System.out.println(" Skill deleted successfully.");
        } else {
            System.out.println(" Skill not found.");
        }
    }
}
