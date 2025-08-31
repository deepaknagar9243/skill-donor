package com.swing;



import javax.swing.*;
import java.awt.*;
import com.model.AdminModel;
import com.service.AdminService;

@SuppressWarnings("serial")
public class AdminLoginFrame extends JFrame {

    private JTextField txtUser;
    private JPasswordField txtPass;
    private JButton btnLogin, btnRegister;
    private AdminService adminService = new AdminService();

    public AdminLoginFrame() {
        setTitle("SkillDonor - Admin Login");
        setSize(420, 240);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel p = new JPanel(new GridLayout(3, 2, 10, 10));
        p.setBorder(BorderFactory.createEmptyBorder(20,20,20,20));

        p.add(new JLabel("Username:"));
        txtUser = new JTextField();
        p.add(txtUser);

        p.add(new JLabel("Password:"));
        txtPass = new JPasswordField();
        p.add(txtPass);

        btnLogin = new JButton("Login");
        btnRegister = new JButton("Register");
        p.add(btnLogin);
        p.add(btnRegister);

        add(p, BorderLayout.CENTER);

        btnLogin.addActionListener(e -> doLogin());
        btnRegister.addActionListener(e -> doRegister());
    }

    private void doLogin() {
        String u = txtUser.getText();
        String p = new String(txtPass.getPassword());
        try {
            if (adminService.login(u, p)) {
                JOptionPane.showMessageDialog(this, "Login successful!");
                dispose();
                new MainMenuFrame().setVisible(true);
            } else {
                JOptionPane.showMessageDialog(this, "Invalid credentials!");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    private void doRegister() {
        String u = txtUser.getText();
        String p = new String(txtPass.getPassword());
        AdminModel a = new AdminModel();
        a.setUsername(u); a.setPassword(p);
        try {
            if (adminService.registerAdmin(a)) {
                JOptionPane.showMessageDialog(this, "Admin registered!");
            } else {
                JOptionPane.showMessageDialog(this, "Registration failed!");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
}
