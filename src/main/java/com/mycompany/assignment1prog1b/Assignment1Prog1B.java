/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.assignment1prog1b;

import java.util.List;
import java.util.Scanner;


public class Assignment1Prog1B {
private static final Scanner scanner = new Scanner(System.in);


    private static final HospitalSystem hospitalSystem = new HospitalSystem();
  
    private static final int DEFAULT_WARD_NUMBER = 1;

    public static void main(String[] args) {
        boolean running = true;
    System.out.println("------------------------------------------------------");
    System.out.println(" Welcome to the MediCare Hospital Admission System");
    System.out.println("--------------------------------------------------------");

    //using a while loop to run through options with infinite loop untill user decides to stop
        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");
            
 //using a swutch case
       switch (choice) {
           //using a swutch case
         case 1:registerPatient();
         case 2:searchPatient();
         case 3: updatePatient();
         case 4:deletePatient();
         case 5:hospitalSystem.displayAllPatients();
         case 6:allocateBed();
         case 7: releaseBed();
         case 8:hospitalSystem.getWard().displayWardLayout();
           case 9: hospitalSystem.getWard().displayAvailableBeds();
     case 10:  hospitalSystem.getWard().displayOccupiedBeds();
             case 11: displayReports();
              case 12: displaySortedPatients();
                  
             case 0: running = false;
                    System.out.println("Goodbye!");
                
                default: System.out.println("Invalid choice. Please select an option from the menu.");
   }
  }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("------------MAIN MENU-------------------");
        System.out.println(" 1.  Register a new patient");
        System.out.println(" 2.  Search for a patient");
        System.out.println(" 3.  Update patient details");
        System.out.println(" 4.  Delete a patient");
        System.out.println(" 5.  Display all patients");
        System.out.println(" 6.  Allocate a bed to an inpatient");
        System.out.println(" 7.  Release a bed");
        System.out.println(" 8.  Display ward layout");
        System.out.println(" 9.  Display available beds");
        System.out.println("10.  Display occupied beds");
        System.out.println("11.  Ward reports");
        System.out.println("12.  Display patients sorted (by surname or ID)");
        System.out.println(" 0.  Exit");
        System.out.println("------------------------------------------------------");
    }

    // Feature 1: Patient Management 
    private static void registerPatient() {
    System.out.println("Register New Patient");
    String patientId = readLine("Enter Patient ID: ");
     String firstName = readLine("Enter First Name: ");
    String lastName = readLine("Enter Last Name: ");
        int age = readInt("Enter Age: ");
     String gender = readLine("Enter Gender: ");
        String medicalCondition = readLine("Enter Medical Condition: ");

        System.out.println("Select Patient Category:");
        System.out.println("1. Inpatient");
        System.out.println("2. Outpatient");
        System.out.println("3. Emergency");
        int categoryChoice = readInt("Enter choice: ");

        try {
            PatientCategory category = PatientCategory.fromChoice(categoryChoice);
            Patient patient;
            if (category == PatientCategory.INPATIENT) {
            patient = new Inpatient(patientId, firstName, lastName, age, gender,
            medicalCondition, DEFAULT_WARD_NUMBER);
            } else {
            patient = new Patient(patientId, firstName, lastName, age, gender,
            medicalCondition, category);
            }

            hospitalSystem.registerPatient(patient);
         System.out.println("Patient registered successfully.");
        } catch (IllegalArgumentException e) {
        System.out.println("Registration failed: " + e.getMessage());
        } catch (DuplicatePatientIdException e) {
         System.out.println("Registration failed: " + e.getMessage());
       }
    }

    private static void searchPatient() {
        System.out.println("\n--- Search Patient ---");
        String patientId = readLine("Enter Patient ID to search: ");
        try {
            Patient patient = hospitalSystem.searchPatient(patientId);
            patient.displayDetails();
        } catch (PatientNotFoundException e) {
            System.out.println(e.getMessage());
                     }
    }

    private static void updatePatient() {
        System.out.println("\n--- Update Patient Details ---");
        String patientId = readLine("Enter Patient ID to update: ");
        try {
            Patient patient = hospitalSystem.searchPatient(patientId);
            System.out.println("Current details:");
            patient.displayDetails();

            String firstName = readLine("Enter new First Name (leave blank to keep current): ");
            if (!firstName.isBlank()) {
                patient.setFirstName(firstName);
            }
            String lastName = readLine("Enter new Last Name (leave blank to keep current): ");
            if (!lastName.isBlank()) {
                patient.setLastName(lastName);
            }
            String ageInput = readLine("Enter new Age (leave blank to keep current): ");
            if (!ageInput.isBlank()) {
                try {
                    patient.setAge(Integer.parseInt(ageInput));
                } catch (NumberFormatException e) {
                    System.out.println("Invalid age entered - age was not updated.");
                }
            }
            String gender = readLine("Enter new Gender (leave blank to keep current): ");
            if (!gender.isBlank()) {
                patient.setGender(gender);
            }
            String medicalCondition = readLine("Enter new Medical Condition (leave blank to keep current): ");
            if (!medicalCondition.isBlank()) {
                patient.setMedicalCondition(medicalCondition);
            }

        System.out.println("Patient details updated successfully.");
        } catch (PatientNotFoundException e) {
            System.out.println(e.getMessage());
      }
    }

    private static void deletePatient() {
        System.out.println("Delete Patient");
        String patientId = readLine("Enter Patient ID to delete: ");
        try {
            hospitalSystem.deletePatient(patientId);
            System.out.println("Patient deleted successfully.");
        } catch (PatientNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    //Feature 2: Bed Management
    private static void allocateBed() {
        System.out.println("Allocate Bed");
        String patientId = readLine("Enter Patient ID: ");
        String bedId = readLine("Enter Bed ID (B01): ");
        try {
            hospitalSystem.allocateBed(patientId, bedId);
            System.out.println("Bed " + bedId.toUpperCase() + " allocated to patient " + patientId + ".");
        } catch (PatientNotFoundException | BedNotAvailableException e) {
            System.out.println("Bed allocation failed: " + e.getMessage());
        }
    }

    private static void releaseBed() {
        System.out.println("Release Bed");
        String patientId = readLine("Enter Patient ID: ");
        try {
            hospitalSystem.releaseBed(patientId);
            System.out.println("Bed released for patient " + patientId + ".");
            
            //i was assisted by claudeAI to come to this conclusion
        } catch (PatientNotFoundException | BedNotAvailableException e) {
            System.out.println("Bed release failed: " + e.getMessage());
        }
    }

    //Feature 3: Reports 
    private static void displayReports() {
        System.out.println("\n--- Ward Reports ---");
        hospitalSystem.displayAllPatients();
        hospitalSystem.getWard().displayAvailableBeds();
        hospitalSystem.getWard().displayOccupiedBeds();
        System.out.println("\nTotal registered patients: " + hospitalSystem.getTotalPatients());
        System.out.println("Total occupied beds: " + hospitalSystem.getTotalOccupiedBeds());
        
        //I was assissted  by claudeAI to print the f statement
        System.out.printf("Ward occupancy: %.2f%%%n", hospitalSystem.getWardOccupancyPercentage());
    }

    private static void displaySortedPatients() {
        System.out.println("Sort Patients");
        System.out.println("1. Sort by Surname");
        System.out.println("2. Sort by Patient ID");
        int choice = readInt("Enter choice: ");

        List<Patient> sorted;
        if (choice == 1){
            sorted = hospitalSystem.getPatientsSortedBySurname();
            
        } else if (choice == 2){
            sorted = hospitalSystem.getPatientsSortedById();
        } else{
            System.out.println("Invalid choice.");
            return;
            
        }

        if (sorted.isEmpty()) {
            System.out.println("No patients registered.");
            return;
            
        }
        for (Patient patient : sorted) {
            patient.displayDetails();
            System.out.println("-----------------------------");
    }
   }

    // Input helpers
    private static String readLine(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a whole number.");
    }
      }
 }
}
