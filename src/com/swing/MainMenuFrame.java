package com.swing;



import javax.swing.*;
import java.awt.*;

@SuppressWarnings("serial")
public class MainMenuFrame extends JFrame {

    public MainMenuFrame() {
        setTitle("SkillDonor - Main Menu");
        setSize(360, 260);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JButton donorBtn = new JButton("Manage Donors");
        JButton logoutBtn = new JButton("Logout");

        JPanel panel = new JPanel(new GridLayout(2,1,10,10));
        panel.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));
        panel.add(donorBtn);
        panel.add(logoutBtn);

        add(panel, BorderLayout.CENTER);

        donorBtn.addActionListener(e -> new DonorFrame().setVisible(true));
        logoutBtn.addActionListener(e -> {
            dispose();
            new AdminLoginFrame().setVisible(true);
        });
    }
}
