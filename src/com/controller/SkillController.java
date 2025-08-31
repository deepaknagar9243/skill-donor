package com.controller;

import java.util.ArrayList;
import java.util.Scanner;

import com.model.SkillModel;
import com.service.SkillService;

public class SkillController {

    private SkillService ss = new SkillService();
    
    private Scanner sc = new Scanner(System.in);

    public void skillMenu() {
        while (true) {
            System.out.println("\n==== Skill Management ====");
            System.out.println("1. Add Skill");
            System.out.println("2. View All Skills");
            System.out.println("3. Delete Skill");
            System.out.println("4. Back");
            System.out.print("Enter your choice: ");
            int ch = Integer.parseInt(sc.nextLine());

            try {
                switch (ch) {
                    case 1:
                    	 System.out.print("Enter Skill Name: ");
                         String skillName = sc.nextLine();
                        System.out.print("Enter Donor ID: ");
                        int donorId =  Integer.parseInt(sc.nextLine());
                        System.out.print("Enter Learner ID: ");
                        int learnerId = Integer.parseInt(sc.nextLine());
                        
                       
                        SkillModel s = new SkillModel(skillName, donorId, learnerId);

                        ss.addSkill(s);
                        break;

                    case 2:
                        ArrayList<SkillModel> list = ss.getAllSkills();
                        for (SkillModel sm : list) {
                            System.out.println("Skill ID: " + sm.getSkill_id() +
                                    ", Donor ID: " + sm.getDonor_id() +
                                    ", Learner ID: " + sm.getLearner_id() +
                                    ", Skill: " + sm.getSkill_name());
                        }
                        break;

                    case 3:
                        System.out.print("Enter Skill ID to delete: ");
                        int skillId =  Integer.parseInt(sc.nextLine());
                        ss.deleteSkill(skillId);
                        break;

                    case 4:
                        return;

                    default:
                        System.out.println(" Invalid choice. Try again.");
                }
            } catch (Exception e) {
                System.out.println(" Error: " + e.getMessage());
            }
        }
    }
}
