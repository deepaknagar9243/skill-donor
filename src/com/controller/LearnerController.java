package com.controller;

import java.util.List;
import java.util.Scanner;

import com.model.LearnerModel;
import com.service.LearnerService;

public class LearnerController {
    static Scanner sc = new Scanner(System.in);
    static LearnerService ls = new LearnerService();

    public void learnerMenu() throws Exception {
        while (true) {
            System.out.println("\n==== Learner Menu ====");
            System.out.println("1. Add Learner");
            System.out.println("2. View All Learners");
            System.out.println("3. View Learner by ID");
            System.out.println("4. Update Learner");
            System.out.println("5. Delete Learner");
            System.out.println("6. Exit to Main Menu");
            System.out.print("Enter choice: ");
            int ch = Integer.parseInt(sc.nextLine());

            switch (ch) {
                case 1:
                    addLearner();
                    break;
                case 2:
                    viewAllLearners();
                    break;
                case 3:
                    viewLearnerById();
                    break;
                case 4:
                    updateLearner();
                    break;
                case 5:
                    deleteLearner();
                    break;
                case 6:
                    return;
                default:
                    System.out.println("Invalid choice.....");
            }
        }
    }

    private static void addLearner() throws Exception {
        System.out.println("Enter Learner ID:");
        int Learner_id = Integer.parseInt(sc.nextLine());
        
        System.out.println("Enter Name:");
        String name = sc.nextLine();
        System.out.println("Enter Email:");
        String email = sc.nextLine();
        System.out.println("Enter Phone:");
        String phone = sc.nextLine();
        
        System.out.println("Enter City:");
        String city = sc.nextLine();
        
        LearnerModel l = new LearnerModel(Learner_id, name, email, phone, city);
        ls.addLearner(l);
        System.out.println("Learner added.");
    }

    private static void viewAllLearners() throws Exception {
        List<LearnerModel> list = ls.getAllLearners();
        for (LearnerModel l : list) {
            System.out.println(l);
        }
    }

    private static void viewLearnerById() throws Exception {
        System.out.print("Enter Learner ID: ");
        int learner_id = Integer.parseInt(sc.nextLine());
        LearnerModel l = ls.getLearnerById(learner_id);
        if (l != null)
            System.out.println(l);
        else
            System.out.println("Learner not found.");
    }

    private static void updateLearner() throws Exception {
        System.out.print("Enter Donor ID to update: ");
        int learner_id = Integer.parseInt(sc.nextLine());
        
        System.out.println("Enter New Name:");
        String name = sc.nextLine();
        System.out.println("Enter New Email:");
        String email = sc.nextLine();
        System.out.println("Enter New Phone:");
       String phone = sc.nextLine();
       
        System.out.println("Enter New City:");
        String city = sc.nextLine();
        LearnerModel l = new LearnerModel(learner_id, name, email, phone, city);
        ls.updateLearner(l);
        System.out.println("Learner updated.");
    }

    private static void deleteLearner() throws Exception {
        System.out.print("Enter Learner ID to delete: ");
        int learner_id = Integer.parseInt(sc.nextLine());
        ls.deleteLearner(learner_id);
        System.out.println("Learner deleted.");
    }
}
