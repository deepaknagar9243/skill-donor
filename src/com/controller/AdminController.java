package com.controller;

import java.util.Scanner;
import com.model.AdminModel;
import com.service.AdminService;

public class AdminController {

    AdminService adminService = new AdminService();
    Scanner sc = new Scanner(System.in);

    public boolean loginMenu() throws Exception {
        boolean loggedIn = false;

        while (!loggedIn) {
            System.out.println("\n===== Admin Menu =====");
            System.out.println("1. Register Admin");
            System.out.println("2. Login Admin");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            int choice = Integer.parseInt(sc.nextLine());
           

            switch (choice)  {
                case 1: 
                    System.out.print("Enter new username: ");
                    String newUser = sc.nextLine();
                    System.out.print("Enter new password: ");
                    String newPass = sc.nextLine();

                    AdminModel admin = new AdminModel();
                    admin.setUsername(newUser);
                    admin.setPassword(newPass);

                    if (adminService.registerAdmin(admin)) {
                        System.out.println(" Admin registered successfully!");
                    } else {
                        System.out.println(" Registration failed!");
                    }
                    break;

                case 2: // Login
                    System.out.print("Enter username: ");
                    String username = sc.nextLine();
                    System.out.print("Enter password: ");
                    String password = sc.nextLine();

                    if (adminService.login(username, password)) {
                        System.out.println(" Login successful!");
                        loggedIn = true;
                        
                        
                    } else {
                        System.out.println(" Invalid credentials!");
                    }
                    break;

                case 3:
                    System.out.println("Exiting...");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
        return loggedIn;
    }
}
