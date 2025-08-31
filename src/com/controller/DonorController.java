package com.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

import com.model.DonorModel;
import com.service.DonorService;

public class DonorController {

	private DonorService donorService;
	private Scanner sc = new Scanner(System.in);

	public DonorController() {
		try {
			donorService = new DonorService();
		} catch (Exception e) {
			System.out.println(" Failed to initialize DonorService: " + e.getMessage());
		}
	}

	public void donorMenu() {
		while (true) {
			System.out.println("\n===== Donor Management Menu =====");
			System.out.println("1. Add Donor");
			System.out.println("2. View All Donors");
			System.out.println("3. View Donor by ID");
			System.out.println("4. View Donor by Qualification");
			System.out.println("5. Delete Donor");
			System.out.println("6. count of Total Qualification");
			System.out.println("7. count of Total Skills");
			System.out.println("8. Update phone No. by Id");
			
			System.out.println("9. Update donor by Id");
			System.out.println("10. Back to Main Menu");
			System.out.print("Enter your choice: ");
			int choice = Integer.parseInt(sc.nextLine());

			switch (choice) {
			case 1:
				addDonor();
				break;
			case 2:
				viewAllDonors();
				break;
			case 3:
				viewDonorById();
				break;
			case 4:
				viewDonorByH();

			case 5:
				deleteDonor();
				break;
			case 6:
				showDonorCountByQualification();
				break;
			case 7:
				showDonorCountByCity();
				break;
			case 8:
				updateDonorPhone();
				break;
			case 9:
				updateDonorById();
				break;
			case 10:
				return;
			default:
				System.out.println(".... Invalid choice. Try again.");
			}
		}
	}

	private void addDonor() {
		try {
			System.out.println("Enter Donor ID to assign: ");
			int donor_id = Integer.parseInt(sc.nextLine());

			System.out.println("Enter Donor Name: ");
			String name = sc.nextLine();

			System.out.println("Enter Donor Email: ");
			String email = sc.nextLine();

			System.out.println("Enter Donor Phone: ");
			String phone = sc.nextLine();

			System.out.println("Enter Donor City: ");
			String city = sc.nextLine();

			System.out.println("Enter Donor Qualification: ");
			String qualification = sc.nextLine();

			DonorModel donor = new DonorModel(donor_id, name, email, phone, city, qualification);
			donorService.addDonor(donor);
			System.out.println("... Donor added successfully.");
		} catch (Exception e) {
			System.out.println(".. Error adding donor: " + e.getMessage());
		}
	}

	private void viewAllDonors() {
		try {
			ArrayList<DonorModel> donors = donorService.getAllDonors();
			if (donors.isEmpty()) {
				System.out.println("No donors found.");
			} else {
				System.out.println("\nList of All Donors:");
				for (DonorModel d : donors) {
					System.out.println(d);
				}
			}
		} catch (Exception e) {
			System.out.println(" Error fetching donors: " + e.getMessage());
		}
	}

	private void viewDonorById() {
		try {
			System.out.print("Enter Donor ID to search: ");
			int id = Integer.parseInt(sc.nextLine());

			List<DonorModel> donor = donorService.getDonor(id);
			if (donor.isEmpty()) {
				System.out.println("... Donor not found....");
			} else {
				System.out.println("Donor Details:");
				for (DonorModel d : donor) {
					System.out.println(d);
				}
			}
		} catch (Exception e) {
			System.out.println("... Error fetching donor: " + e.getMessage());
		}
	}

	private void viewDonorByH() {
		try {
			System.out.print("Enter Donor Higher Qualification to search: ");
			String higher_qualification = sc.nextLine();

			List<DonorModel> donor = donorService.getDonorByH(higher_qualification);
			if (donor.isEmpty()) {
				System.out.println("... Donor not found....");
			} else {
				System.out.println("Donor Details:");
				for (DonorModel d : donor) {
					System.out.println(d);
				}
			}
		} catch (Exception e) {
			System.out.println("... Error fetching donor: " + e.getMessage());
		}
	}

	private void deleteDonor() {
		try {
			System.out.print("Enter Donor ID to delete: ");
			int id = Integer.parseInt(sc.nextLine());
			donorService.deleteDonor(id);
			System.out.println(" Donor deleted successfully.");
		} catch (Exception e) {
			System.out.println("..Error deleting donor: " + e.getMessage());
		}
	}
	
	private void showDonorCountByQualification() {
	    try {
	        Map<String, Integer> data = donorService.getDonorCountByQualification();
	        System.out.println("Qualification-wise Donor Count:");
	        System.out.println("----------------------------------");
	        for (Map.Entry<String, Integer> entry : data.entrySet()) {
	            System.out.println("Qualification: " + entry.getKey() + " | Count: " + entry.getValue());
	        }
	        System.out.println("----------------------------------\n");
	    } catch (Exception e) {
	        System.out.println("Error: " + e.getMessage());
	    }
	}
	
	private void showDonorCountByCity() {
	    try {
	        Map<String, Integer> cityCountMap = donorService.getDonorCountByCity();
	        System.out.println("\n--- Donor Count by City ---");
	        for (Map.Entry<String, Integer> entry : cityCountMap.entrySet()) {
	            System.out.println("City: " + entry.getKey() + " | Count: " + entry.getValue());
	        }
	        System.out.println("-----------------------------\n");
	    } catch (Exception e) {
	        System.out.println("Error: " + e.getMessage());
	    }
	}


	private void updateDonorPhone() {
	    try {
	        System.out.print("Enter Donor ID to update phone number: ");
	        int id = Integer.parseInt(sc.nextLine());
	       

	        System.out.print("Enter new phone number: ");
	        String newPhone = sc.nextLine();

	        donorService.updateDonorPhone(id, newPhone);
	    } catch (Exception e) {
	        System.out.println(" Error updating phone number: " + e.getMessage());
	    }
	}
	
	
	private void updateDonorById() {
	    try {
	       // Scanner sc = new Scanner(System.in);
	      

	        System.out.print("Enter Donor ID to update: ");
	        int id = Integer.parseInt(sc.nextLine());
	       
	        System.out.print("Enter new Name: ");
	       String nname = sc.nextLine();

	        System.out.print("Enter new Email: ");
	        String nemail = sc.nextLine();
	        System.out.print("Enter new Phone: ");
	        String nphone = sc.nextLine();
	        
	        System.out.print("Enter new City: ");
	        String ncity = sc.nextLine();

	        System.out.print("Enter new Higher Qualification: ");
	        String nhigher_qualification = sc.nextLine();

	        DonorModel d = new DonorModel(id,nname,nemail, nphone,ncity, nhigher_qualification );
	        
	        donorService.updateDonor(d);

	        System.out.println("Donor updated successfully!");

	    } catch (Exception e) {
	        System.out.println("Something went wrong: " + e.getMessage());
	    }
	}

}
