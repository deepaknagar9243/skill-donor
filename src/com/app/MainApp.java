package com.app;

import javax.swing.*;


import com.swing.DonorFrame;
import com.swing.LearnerUI;
import com.swing.SkillUI;
import com.swing.AdminLoginFrame;
import java.awt.*;

@SuppressWarnings("serial")
public class MainApp extends JFrame  {

    public MainApp() {
        setTitle("SkillDonor Management System - Dashboard");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(6, 1, 10, 10));

        JLabel title = new JLabel("Welcome to SkillDonor App", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        add(title);

        // Buttons
        JButton adminBtn = new JButton("Manage Admins");
        JButton donorBtn = new JButton("Manage Donors");
        JButton learnerBtn = new JButton("Manage Learners");
        JButton skillBtn = new JButton("Manage Skills");
        JButton exitBtn = new JButton("Exit");

        // Add to layout
        add(adminBtn);
        add(donorBtn);
        add(learnerBtn);
        add(skillBtn);
        add(exitBtn);

        // Action Listeners
        adminBtn.addActionListener(e -> {
            new AdminLoginFrame().setVisible(true);
        });

        donorBtn.addActionListener(e -> {
            new DonorFrame().setVisible(true);
        });

        learnerBtn.addActionListener(e -> {
            new LearnerUI().setVisible(true);
        });

        skillBtn.addActionListener(e -> {
            new SkillUI().setVisible(true);
        });

        exitBtn.addActionListener(e -> {
            System.exit(0);
        });
    }

    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new MainApp().setVisible(true));
    }
}
