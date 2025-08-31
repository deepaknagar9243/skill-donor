package com.swing;

import com.dao.LearnerDao;
import com.model.LearnerModel;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.util.List;

@SuppressWarnings("serial")
public class LearnerUI extends JFrame {
    private JTextField txtId, txtName, txtEmail, txtPhone, txtCity;
    private JTable table;
    private DefaultTableModel model;
    private LearnerDao dao;

    public LearnerUI() {
        setTitle("Learner Management");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        try {
            dao = new LearnerDao();
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "DB Error: " + e.getMessage());
        }

        JPanel inputPanel = new JPanel(new GridLayout(6, 2, 10, 10));
        inputPanel.setBorder(BorderFactory.createTitledBorder("Learner Details"));

        inputPanel.add(new JLabel("Learner ID:"));
        txtId = new JTextField();
        inputPanel.add(txtId);

        inputPanel.add(new JLabel("Name:"));
        txtName = new JTextField();
        inputPanel.add(txtName);

        inputPanel.add(new JLabel("Email:"));
        txtEmail = new JTextField();
        inputPanel.add(txtEmail);

        inputPanel.add(new JLabel("Phone:"));
        txtPhone = new JTextField();
        inputPanel.add(txtPhone);

        inputPanel.add(new JLabel("City:"));
        txtCity = new JTextField();
        inputPanel.add(txtCity);

        JButton btnAdd = new JButton("Add Learner");
        JButton btnUpdate = new JButton("Update Learner");
        JButton btnDelete = new JButton("Delete Learner");
        JButton btnView = new JButton("View All");

        inputPanel.add(btnAdd);
        inputPanel.add(btnUpdate);
        inputPanel.add(btnDelete);
        inputPanel.add(btnView);

        model = new DefaultTableModel(new String[]{"ID", "Name", "Email", "Phone", "City"}, 0);
        table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);

        add(inputPanel, BorderLayout.NORTH);
        add(scroll, BorderLayout.CENTER);

        // Add Learner
        btnAdd.addActionListener(e -> {
            try {
                LearnerModel l = new LearnerModel(
                        Integer.parseInt(txtId.getText()),
                        txtName.getText(),
                        txtEmail.getText(),
                        txtPhone.getText(),
                        txtCity.getText()
                );
                dao.addLearner(l);
                JOptionPane.showMessageDialog(this, "Learner Added Successfully!");
                loadLearners();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        // Update Learner
        btnUpdate.addActionListener(e -> {
            try {
                LearnerModel l = new LearnerModel(
                        Integer.parseInt(txtId.getText()),
                        txtName.getText(),
                        txtEmail.getText(),
                        txtPhone.getText(),
                        txtCity.getText()
                );
                dao.updateLearner(l);
                JOptionPane.showMessageDialog(this, "Learner Updated Successfully!");
                loadLearners();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        // Delete Learner
        btnDelete.addActionListener(e -> {
            try {
                int id = Integer.parseInt(txtId.getText());
                dao.deleteLearner(id);
                JOptionPane.showMessageDialog(this, "Learner Deleted Successfully!");
                loadLearners();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        // View All Learners
        btnView.addActionListener(e -> loadLearners());

        // Table row click → load in input fields
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                txtId.setText(model.getValueAt(row, 0).toString());
                txtName.setText(model.getValueAt(row, 1).toString());
                txtEmail.setText(model.getValueAt(row, 2).toString());
                txtPhone.setText(model.getValueAt(row, 3).toString());
                txtCity.setText(model.getValueAt(row, 4).toString());
            }
        });

        setVisible(true);
    }

    private void loadLearners() {
        try {
            List<LearnerModel> list = dao.getAllLearners();
            model.setRowCount(0);
            for (LearnerModel l : list) {
                model.addRow(new Object[]{l.getLearner_id(), l.getName(), l.getEmail(), l.getPhone(), l.getCity()});
            }
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error Loading Learners: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new LearnerUI());
    }
}
