package com.controller;

import java.util.Scanner;

public class MainController {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);
        DonorController donorController = new DonorController();
        LearnerController learnerController = new LearnerController();
        SkillController skillController = new SkillController();
        AdminController adminController = new AdminController();
       
        System.out.println("===== Welcome to SkillDonor Management System =====");
        System.out.println("\n===== SkillDonorApp =====");
        System.out.println("\n===== हर हुनर किसी की ज़िंदगी बदल सकता है। =====");
        // Admin Login
        
       /* boolean loggedIn = false;
        while (!loggedIn) {
            System.out.print("Enter Admin Username: ");
            String username = sc.nextLine();
            System.out.print("Enter Admin Password: ");
            String password = sc.nextLine();

            
            
            if (username.equals("deepak") && password.equals("deepak123")) {
                System.out.println("... Login successful!");
                loggedIn = true;
            } else {
                System.out.println("... Invalid credentials. Try again.");
            }
        }
        */
        
        // Main Menu
        
        
        if (adminController.loginMenu()) {
        while (true) {
          
            System.out.println("\n===== Main Menu =====");
            System.out.println("1. Donor Management");
            System.out.println("2. Learner Management");
            System.out.println("3. Skill Management");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    donorController.donorMenu();
                    break;
                case 2:
                    learnerController.learnerMenu();
                    break;
                case 3:
                    skillController.skillMenu();
                    break;
                case 4:
                    System.out.println(" Exiting... Thank you for using SkillDonor!");
                    sc.close();
                    System.exit(0);
                default:
                    System.out.println(" Invalid choice. Try again.");
            }
        }
    }
}
}
