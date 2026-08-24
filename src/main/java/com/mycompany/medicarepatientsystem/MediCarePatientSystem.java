package com.mycompany.medicarepatientsystem;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author ST10542227
 */
public class MediCarePatientSystem {
  private static final Scanner input = new Scanner(System.in); 
  private static final ArrayList <Patient> patients = new ArrayList <Patient> ();
  
    public static void main(String[] args) {//start of main method
        
        BedManagement manage = new BedManagement();
        
        
        
        
        
        
        
        
        
        
        
        
        //
        int option;
            //menu options
            System.out.println("Please select one of the following menu items:");
            System.out.println("(1) Search For A Patient.");
            System.out.println("(2) update Patient.");
            System.out.println("(3) Delete a Patient.");
            System.out.println("(4) Print s report.");
            System.out.println("(5) Exit Patient Application.");
            
            //user input selection
            System.out.print("Enter Your Choice (1-5): ");
            option = input.nextInt();
            input.nextLine();
            
            //creating menu content
            switch (option) {
                case 1 -> searchForPatient();
                case 2 -> updatePatient();
                case 3 -> deletePatient();
                case 4 -> printPatientReport();
                case 5 -> DisplayAllRegisteredPatient();
                default -> {
                    System.out.println("System Exit.");
          }
           }
       }
    public static void registerPatient() {
    // user registration input
        System.out.println("Enter Patient ID: ");
        String patientID = input.nextLine();
        System.out.println("Enter first name: ");
        String firstname = input.nextLine();
        System.out.println("Enter Last name: ");
        String lastname = input.nextLine();
        System.out.println("Enter gender: ");
        String gender = input.nextLine();
        System.out.println("Enter Age: ");
        int age = Integer.parseInt(input.nextLine());
        System.out.println("Enter Medical Condition: ");
        String medicalCondition = input.nextLine();
        System.out.println("Enter Categort (INPATIENT, OUTPATIENT, OR EMEGERNCY): ");
        PatientCategory category = PatientCategory.valueOf(input.nextLine().trim().toUpperCase());
        Patient patient = new Patient (patientID, firstname, lastname, gender, age, medicalCondition, category);
        patients.add(patient);
        System.out.println("Patient Registered Successfully.");
        patient.displayDetails();
}

 public static void searchForPatient(){
         //User Prompt for sear main id
    System.out.print("Enter Patient ID to search: ");
    String searchID = input.nextLine();
    Patient foundPatient = searchPatientByID(patients, searchID);
    //patient search results if found or not found
    if (foundPatient != null){
        System.out.println("======Search_Results======");
        System.out.println("----------------------------------------------");
        System.out.println("Patient Found: ");
        System.out.println("-----------------------------------------------");
        
    }else{
        System.out.println("======Search_Results======");
        System.out.println("----------------------------------------------");
        System.out.println("No Patient found with ID: " + searchID);
        
        System.out.println("-----------------------------------------------");
    }
    }//end of main method
    
 //method to
    public static  Patient searchPatientByID(ArrayList <Patient> patients, String searchID){
        for (Patient patient : patients){
            if (patient.getPatientID().equalsIgnoreCase(searchID)){
                return patient;
            }
        }
        return null;
    }//end of static patient method
    
    //method to update patient 
    public static void updatePatient(){
        System.out.print("Enter Patient ID");
    }
    
    public static void deletePatient(){
        
    }
    
    //public
    public static void printPatientReport(){
        
    }
    
    //
    public static void Patient(){
        
    }
    
    //
     public static void DisplayAllRegisteredPatient(){
         
     }
     
}//end of class 
    