package com.mycompany.medicarepatientsystem;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author ST10542227
 */
public class MediCarePatientSystem {
    // Main method
    public static void main(String[] args) {

        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Create BedManagement object
        BedManagement manage = new BedManagement();

        // Variable used to store menu choice
        int choice = 0;

        // Continue displaying the menu until
        // the user chooses option 13
        while (choice != 13) {
            // Display the menu
            System.out.println();
            System.out.println("==============================");
            System.out.println("     MEDICARE CLINIC SYSTEM");
            System.out.println("==============================");

            System.out.println("1. Register Patient");
            System.out.println("2. Search Patient");
            System.out.println("3. Update Patient");
            System.out.println("4. Delete Patient");
            System.out.println("5. Display All Patients");
            System.out.println("6. Sort Patients");
            System.out.println("7. Allocate Consultation Bed");
            System.out.println("8. Release Consultation Bed");
            System.out.println("9. Display Bed Layout");
            System.out.println("10. Display Available Beds");
            System.out.println("11. Display Occupied Beds");
            System.out.println("12. Display Reports");
            System.out.println("13. Exit");

            // Ask the user for a menu choice
            System.out.print("Enter your choice: ");

            try {
                // Read the choice
                choice = input.nextInt();
                // Remove the Enter key from Scanner
                input.nextLine();
                // Check the user's choice
                if (choice == 1) {
                    registerPatient(input, manage);
                } else if (choice == 2) {
                    searchPatient(input, manage);
                } else if (choice == 3) {
                    updatePatient(input, manage);
                } else if (choice == 4) {
                    deletePatient(input, manage);
                } else if (choice == 5) {
                    manage.displayAllPatients();
                } else if (choice == 6) {
                    displaySortMenu(input, manage);
                } else if (choice == 7) {
                    allocateBed(input, manage);
                } else if (choice == 8) {
                    releaseBed(input, manage);
                } else if (choice == 9) {
                    manage.displayWardLayout();
                } else if (choice == 10) {
                    manage.displayAvailableBeds();
                } else if (choice == 11) {
                    manage.displayOccupiedBeds();
                } else if (choice == 12) {
                    displayReports(manage);
                } else if (choice == 13) {
                    System.out.println("Thank you for using " + "MediCare Clinic.");
                } else {
                    // Display an error message for
                    // an incorrect menu option
                    System.out.println("Invalid menu option.");
                }
            } catch (Exception e) {
                System.out.println("Invalid input. Please enter a number.");
                input.nextLine();
            }
        }
    }

    // ==================================================
    // DISPLAY SORT MENU
    // ==================================================

    public static void displaySortMenu(
            Scanner input,
            BedManagement manage) {
        System.out.println();
        System.out.println("SORT PATIENTS BY:");
        System.out.println("1. Last Name");
        System.out.println("2. Patient ID");
        System.out.print("Enter your choice: ");
        int choice = input.nextInt();
        input.nextLine();

        if (choice == 1) {
            manage.displaySortedPatients();
        } else if (choice == 2) {
            manage.displayPatientsById();
        } else {
            System.out.println("Invalid choice.");
        }
    }//end of method

    // ==================================================
    // REGISTER PATIENT
    // ==================================================

    public static void registerPatient(
            Scanner input,
            BedManagement manage) {

        System.out.println();
        System.out.println("REGISTER PATIENT");
        System.out.println("----------------");

        // Get Patient ID
        System.out.print("Patient ID: ");
        String id = input.nextLine();

        // Get first name
        System.out.print("First Name: ");
        String firstName = input.nextLine();

        // Get last name
        System.out.print("Last Name: ");
        String lastName = input.nextLine();

        // Get age
        System.out.print("Age: ");
        int age = input.nextInt();

        // Clear Scanner
        input.nextLine();

        // Get gender
        System.out.print("Gender: ");
        String gender = input.nextLine();

        // Get medical condition
        System.out.print("Medical Condition: ");
        String condition = input.nextLine();

        // Display patient categories
        System.out.println();
        System.out.println("Patient Category");
        System.out.println("1. INPATIENT");
        System.out.println("2. OUTPATIENT");
        System.out.println("3. Emergency");
        // Ask user to select category
        System.out.print("Choose category: ");
        int categoryChoice = input.nextInt();
        // Clear Scanner
        input.nextLine();
        // Variable to store category
        PatientCategory category;
        
        // Select category
        if (categoryChoice == 1) {
            category = PatientCategory.INPATIENT;
        } else if (categoryChoice == 2) {
            category = PatientCategory.OUTPATIENT;
        } else {
            category = PatientCategory.EMERGENCY;
        }

        // Create a Patient variable
        Patient patient;

        // Check if patient is a referral patient
        if (category == PatientCategory.INPATIENT) {
            // Get referral-specific information
            System.out.print("Enter Ward Number: ");
            int wardNumber = Integer.parseInt(input.nextLine());
            System.out.print("Enter Bed Number: ");
            int bedNumber = Integer.parseInt(input.nextLine());
            

            // Create Patient object
            // This demonstrates inheritance
           patient = new Inpatient(
                wardNumber,       
                bedNumber,       
                id,
                firstName,
                lastName,
                gender,           
                age,              
                condition,
                category);

        } else {

            // Create normal Patient object
            patient = new Patient(
                    id,
                    firstName,
                    lastName,
                    gender,
                    age,
                    condition,
                    category);
        }

        // Add patient to the manage
        manage.registerPatient(patient);

        // If referral patient, automatically allocate a bed
        if (category == PatientCategory.INPATIENT) {
            manage.allocateBed(id);
        }
    }

    // ==================================================
    // SEARCH PATIENT
    // ==================================================

    public static void searchPatient(Scanner input, BedManagement manage) {
        // Ask for Patient ID
        System.out.print("Enter Patient ID: ");
        String id = input.nextLine();
        // Search for patient
        Patient patient = manage.searchPatient(id);
        // Check if patient was found
        if (patient != null) {
            // Display patient
            patient.displayDetails();
            // Show bed if allocated
            String bed = manage.getPatientBed(id);
            if (bed != null) {
                System.out.println("Allocated Bed: " + bed);
            }
        } else {
            // Patient was not found
            System.out.println("Patient not found.");
        }
    }

    // ==================================================
    // UPDATE PATIENT
    // ==================================================

    public static void updatePatient(Scanner input, BedManagement manage) {
        // Ask for Patient ID
        System.out.print("Enter Patient ID: ");
        String id = input.nextLine();
        // Search for patient
        Patient patient = manage.searchPatient(id);
        // Check if patient exists
        if (patient != null) {
            // Get new first name
            System.out.print("Enter new first name: ");
            String firstName = input.nextLine();
            // Get new last name
            System.out.print("Enter new last name: ");
            String lastName = input.nextLine();
            // Get new age
            System.out.print("Enter new age: ");
            int age = input.nextInt();
            // Clear Scanner
            input.nextLine();
            // Get new gender
            System.out.print("Enter new gender: ");
            String gender = input.nextLine();
            // Get new medical condition
            System.out.print("Enter new medical condition: ");

            String condition = input.nextLine();
            // Update patient information
            manage.updatePatient(
                    id,
                    firstName,
                    lastName,
                    age,
                    gender,
                    condition);
        } else {
            // Patient was not found
            System.out.println(
                    "Patient not found.");
        }
    }

    // ==================================================
    // DELETE PATIENT
    // ==================================================

    public static void deletePatient(Scanner input, BedManagement manage) {
        // Ask for Patient ID
        System.out.print("Enter Patient ID: ");
        String id = input.nextLine();
        // Delete patient
        manage.deletePatient(id);
    }

    // ==================================================
    // ALLOCATE BED
    // ==================================================

    public static void allocateBed(
            Scanner input,BedManagement manage) {

        // Ask for referral patient ID
        System.out.print("Enter  Inpatient Patient ID: ");

        String patientId = input.nextLine();

        // Allocate bed
        manage.allocateBed(patientId);
    }

    // ==================================================
    // RELEASE BED
    // ==================================================

    public static void releaseBed(Scanner input, BedManagement manage) {
        System.out.println();
        System.out.println("RELEASE BED");
        System.out.println("1. Release by Bed Number");
        System.out.println("2. Release by Patient ID");
        System.out.print("Enter your choice: ");
        int choice = input.nextInt();
        input.nextLine();
        if (choice == 1) {
            // Ask for bed number
            System.out.print("Enter Bed Number: ");
            String bedNumber = input.nextLine();
            // Release bed
            manage.releaseBed(bedNumber);
        } else if (choice == 2) {
            // Ask for patient ID
            System.out.print("Enter Patient ID: ");
            String patientId = input.nextLine();
            // Release bed
            manage.releaseBedByPatientId(patientId);
        } else {
            System.out.println("Invalid choice.");
        }
    }

    // ==================================================
    // REPORTS
    // ==================================================

    public static void displayReports(BedManagement manage) {
        System.out.println();
        System.out.println("==============================");
        System.out.println("     MEDICARE CLINIC REPORT");
        System.out.println("==============================");
        // Display total patients
        System.out.println("Total Registered Patients: " + manage.getTotalPatients());

        // Display occupied beds
        System.out.println("Total Occupied Beds: " + manage.getOccupiedBeds());
        // Display available beds
        System.out.println(
                "Total Available Beds: "
                + manage.getAvailableBeds());
        // Display occupancy percentage
        System.out.println("Clinic Occupancy: " + String.format("%.1f", manage.getOccupancyPercentage())
                + "%");
    }
}