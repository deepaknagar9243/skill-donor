package com.swing;



import com.dao.SkillDao;
import com.model.SkillModel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

@SuppressWarnings("serial")
public class SkillUI extends JFrame {

    private JTextField txtSkillName, txtDonorId, txtLearnerId, txtSkillId;
    private JTable table;
    private DefaultTableModel model;
    private SkillDao dao;

    public SkillUI() {
        setTitle("Skill Management");
        setSize(600, 400);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        try {
            dao = new SkillDao();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Database Connection Error: " + e.getMessage());
        }

        // 🔹 Top Panel for form
        JPanel topPanel = new JPanel(new GridLayout(4, 2, 5, 5));
        topPanel.add(new JLabel("Skill ID (for Delete):"));
        txtSkillId = new JTextField();
        topPanel.add(txtSkillId);

        topPanel.add(new JLabel("Donor ID:"));
        txtDonorId = new JTextField();
        topPanel.add(txtDonorId);

        topPanel.add(new JLabel("Learner ID:"));
        txtLearnerId = new JTextField();
        topPanel.add(txtLearnerId);

        topPanel.add(new JLabel("Skill Name:"));
        txtSkillName = new JTextField();
        topPanel.add(txtSkillName);

        add(topPanel, BorderLayout.NORTH);

        // 🔹 Center Panel for table
        String[] colNames = {"Skill ID", "Donor ID", "Learner ID", "Skill Name"};
        model = new DefaultTableModel(colNames, 0);
        table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);
        add(scroll, BorderLayout.CENTER);

        // 🔹 Bottom Panel for buttons
        JPanel bottomPanel = new JPanel();
        JButton btnAdd = new JButton("Add Skill");
        JButton btnView = new JButton("View All");
        JButton btnDelete = new JButton("Delete Skill");

        bottomPanel.add(btnAdd);
        bottomPanel.add(btnView);
        bottomPanel.add(btnDelete);
        add(bottomPanel, BorderLayout.SOUTH);

        // Action Listeners
        btnAdd.addActionListener(e -> addSkill());
        btnView.addActionListener(e -> loadSkills());
        btnDelete.addActionListener(e -> deleteSkill());
    }

    private void addSkill() {
        try {
            int donorId = Integer.parseInt(txtDonorId.getText());
            int learnerId = Integer.parseInt(txtLearnerId.getText());
            String skillName = txtSkillName.getText();

            SkillModel sm = new SkillModel(0, skillName, donorId, learnerId);
            dao.addSkill(sm);

            JOptionPane.showMessageDialog(this, "Skill Added Successfully!");
            loadSkills();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error Adding Skill: " + ex.getMessage());
        }
    }

    private void loadSkills() {
        try {
            model.setRowCount(0); // clear table
            ArrayList<SkillModel> list = dao.getAllSkills();
            for (SkillModel sm : list) {
                Object[] row = {sm.getSkill_id(), sm.getDonor_id(), sm.getLearner_id(), sm.getSkill_name()};
                model.addRow(row);
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error Loading Skills: " + ex.getMessage());
        }
    }

    private void deleteSkill() {
        try {
            int skillId = Integer.parseInt(txtSkillId.getText());
            dao.deleteSkill(skillId);
            JOptionPane.showMessageDialog(this, "Skill Deleted Successfully!");
            loadSkills();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error Deleting Skill: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SkillUI().setVisible(true));
    }
}
