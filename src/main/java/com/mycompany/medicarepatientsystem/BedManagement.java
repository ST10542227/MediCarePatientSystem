
package com.mycompany.medicarepatientsystem;

import java.util.ArrayList;

/**
 *
    String [][] occupied = new String [4][5];
    boolean [][] bedOccupied;
 * @author ST10542227
 */
public class BedManagement {
    //managing beds in the ward
    private WardBeds [][] wardbedLayout;
   // array list to store patient details
    ArrayList <Patient> patients ;
   
    
    public BedManagement(){
        patients = new ArrayList <Patient> ();
        //bedPatientId = new String [20];//total beds
        wardbedLayout = new WardBeds [4][5];
        
        //create 20 beds
        createBeds();
    }
 
    //create beds method
    public void createBeds(){
    //number from 1
    int bedNumber = 1;
    
    //outer loop to move through the rows and inner loop to move through the columns
    for(int row =0; row < wardbedLayout.length; row++){//start of outer loop
         for(int col = 0; col < wardbedLayout[row].length; col++){//start inner for loop
             //variable to store bed name
             String bedName;
                if (bedNumber < 10){//start if
                    bedName = "BO" + bedNumber;
                }//end if 
                else{//start else
                    bedName = "B" + bedNumber;
                }//end Else
                
                //creating a wardbed object plus adding to move to the next number
                wardbedLayout [row][col] = new WardBeds (bedName);
                bedNumber ++;
            }//end inner for loop
    }//end of outer loop
}//end of method
   
    //Register Patient
    public void registerPatient (Patient patient){//start register method
        //check if patient id is already there
        Patient existing =searchPatient (patient.getPatientID());
        if(existing != null){
            System.out.println("Patient ID already exists!");
            return;
        }
        
        //add to the Arraylist
        patients.add(patient);
        System.out.println("Patient registered successfully."); //success output
    }//end register method
    
    //Search Patient
    public Patient searchPatient (String patientId){
        //loop thru the arraylist
        for (int i = 0; i < patients.size(); i++){
            Patient patient = patients.get(i);
            if(patient.getPatientID().equals(patientId)) {
                return patient; //if found
            }
        }
        return null; //if not found
    }//end of search method
    
    //update patient
    public void updatePatient(String patientID, String firstName, String lastName, int age, String gender, 
            String medicalCondition){//start of update method
        //search for the patient
        Patient patient = searchPatient(patientID);
        if(patient != null){
          //update patient info
          patient.setFirstName(firstName);
          patient.setLastName(lastName);
          patient.setAge(age);
          patient.setGender(gender);
          patient.setMedicalCondition(medicalCondition);
          System.out.println("Patient updated successfully."); //success output
        }else {
            System.out.println("Patient not found.");
        }
        
    }//end of update method
    
    //DELETE PATIENT
    public void deletePatient(String patientId){
        Patient patient = searchPatient(patientId); //search forpatient
        if (patient != null) {
            //release any bed allocated to this patient
            releaseBedByPatientId(patientId);
            patients.remove(patient);//remove from arraylist
            System.out.println("Patient Deleted successfully.");
        } else {
            System.out.println("Patient not found.");
        }
    }//end of delete method
    
    //Dsiplay all patients
    public void displayAllPatients(){
          // Check whether the ArrayList is empty
        if (patients.size() == 0) {
            System.out.println("No patients registered.");
            return;
        }
        // Loop through all patients
        for (int i = 0; i < patients.size(); i++) {
            // Get the patient
            Patient patient = patients.get(i);
            // Display patient information
            patient.displayDetails();
        }
    }//end display all method
    
   //SORT PATIENTS BY LAST NAME (Manual Bubble Sort)
    public void sortPatientsByLastName() {
        // Bubble sort using last name
        for (int i = 0; i < patients.size() - 1; i++) {
            for (int h = 0; h < patients.size() - 1 - i; h++) {
                // Get two patients to compare
                Patient p1 = patients.get(h);
                Patient p2 = patients.get(h + 1);
                // Compare last names
                if (p1.getLastName().compareTo(p2.getLastName()) > 0) {
                    // Swap the patients
                    patients.set(h, p2);
                    patients.set(h + 1, p1);
                }
            }
        }
    }//end of sort patient method
    
   // SORT PATIENTS BY ID (Manual Bubble Sort)
    public void sortPatientsById() {
        // Bubble sort using patient ID
        for (int i = 0; i < patients.size() - 1; i++) {
            for (int h = 0; h < patients.size() - 1 - i; h++) {
                Patient p1 = patients.get(h);
                Patient p2 = patients.get(h + 1);
                // Compare patient IDs
                if (p1.getPatientID().compareTo(p2.getPatientID()) > 0) {
                    // Swap the patients
                    patients.set(h, p2);
                    patients.set(h + 1, p1);
                }
            }
        }
    }//end sort by ID method
    
   // DISPLAY SORTED PATIENTS BY LAST NAME
     public void displaySortedPatients() {
        // Sort patients first
        sortPatientsByLastName();
        System.out.println();
        System.out.println("PATIENTS SORTED BY LAST NAME");
        System.out.println("----------------------------");

        // Display sorted patients
        displayAllPatients();
    }//end of display sorted method
     
  // DISPLAY SORTED PATIENTS BY ID
      public void displayPatientsById() {
        // Sort patients by ID
        sortPatientsById();
        System.out.println();
        System.out.println("PATIENTS SORTED BY ID");
        System.out.println("----------------------");
        // Display sorted patients
        displayAllPatients();
    }//end of display patients
      
 // DISPLAY Ward LAYOUT
       public void displayWardLayout() {
        System.out.println();
        System.out.println("WARD LAYOUT");
        System.out.println("----------------------------");
        // Outer loop goes through the rows
        for (int row = 0; row < wardbedLayout.length; row++) {
            // Inner loop goes through the columns
            for (int column = 0;
                 column < wardbedLayout[row].length;
                 column++){
                // Get the current room
                WardBeds bed =
                        wardbedLayout[row][column];
                // Check room status
                if (bed.isOccupied()) {
                    System.out.print( "["+ bed.getBedNumber() + " OCCUPIED] ");
                } else {
                 System.out.print("["+ bed.getBedNumber()+ " AVAILABLE] ");
                }
            }
            // Move to the next line after each row
            System.out.println();
        }
    }//end of display bed
    
   // DISPLAY AVAILABLE BEDS 
       public void displayAvailableBeds(){
        System.out.println();
        System.out.println("AVAILABLE BEDS");
        System.out.println("----------------");
        boolean found = false;
        // Loop through the rows
        for (int row = 0; row < wardbedLayout.length; row++) {
            // Loop through the columns
            for (int column = 0;
                 column < wardbedLayout[row].length;
                 column++) {
                // Get the current BED
                 WardBeds bed =
                        wardbedLayout[row][column];
                // Check if BED is available
                if (!bed.isOccupied()) {

                    System.out.println(
                            bed.getBedNumber());
                    found = true;
                   }
            }
        }

        if (!found) {
            System.out.println("No available beds.");
        }
    }//End of display method
 
  // DISPLAY OCCUPIED BEDS
     public void displayOccupiedBeds() {
        System.out.println();
        System.out.println("OCCUPIED BEDS");
        System.out.println("----------------");
        boolean found = false;
        // Loop through the rows
        for (int row = 0; row < wardbedLayout.length; row++) {
            // Loop through the columns
            for (int column = 0;
                 column < wardbedLayout[row].length;
                 column++) {
                WardBeds beds =
                        wardbedLayout[row][column];
                // Check if BED is occupied
                if (beds.isOccupied()) {
                    // Display BED information
                    beds.displayBed();
                    found = true;
                }
            }//end of inner for loop
        }//end outer for loop
        if (!found) {
            System.out.println("No occupied beds.");
        }
    }//end of occupied method
     
 // ALLOCATE BED
     public void allocateBed(String patientId) {
        // Search for the patient
        Patient patient = searchPatient(patientId);
        // Check if patient exists
        if (patient == null) {
            System.out.println("Patient not found.");
            return;
        }
        // Only inpatients patients may get rooms
        if (patient.getCategory()!= PatientCategory.INPATIENT) {
            System.out.println("Only inpatient patients " + "can be allocated a bed.");
            return;
        }
        // Check if patient already has a room
        if (getPatientBed(patientId) != null) {
            System.out.println("Patient already has a room allocated.");
            return;
        }
        // Loop through all rows
        for (int row = 0;
             row < wardbedLayout.length;
             row++) {

            // Loop through all columns
            for (int column = 0;
                 column < wardbedLayout[row].length;
                 column++) {

                // Get the current bed
                WardBeds bed =
                        wardbedLayout[row][column];
                // Check if bed is available
                if (!bed.isOccupied()) {
                    // Allocate BED
                    bed.allocateBed(patientId);
                    System.out.println("Room "+ bed.getBedNumber()+ " allocated to patient "
                            + patientId);
                    // Stop the method
                    return;
                }
            }
        }
         // No available BED was found
        System.out.println("No beds available.");
    }//end of method
     
  // RELEASE BED BY BED NUMBER    
      public void releaseBed(String bedNumber) {
        // Loop through all rows
        for (int row = 0;
             row < wardbedLayout.length;
             row++) {
            // Loop through all columns
            for (int column = 0;
                 column < wardbedLayout[row].length;
                 column++) {
                // Get the current bed
                WardBeds bed =
                        wardbedLayout[row][column];
                // Check the room number
                if (bed.getBedNumber().equals(bedNumber)) {
                    // Check if bed is occupied
                    if (bed.isOccupied()) {
                        // Release the bed
                        bed.releaseBed();
                        System.out.println("Bed released successfully.");
                    } else {
                        System.out.println("Bed is already available.");
                    }
                    // Stop the method
                    return;
                }
            }
        }

        // Bed was not found
        System.out.println(
                "BED not found.");
    }//end release method
      
    // RELEASE BEDS BY PATIENT ID  
      public void releaseBedByPatientId(String patientId) {
        // Get the bed allocated to this patient
        String bedNumber = getPatientBed(patientId);
        if (bedNumber != null) {
            // Release the bed
            releaseBed(bedNumber);
        } else {
            System.out.println( "Patient has no bed allocated.");
        }
    }//end of method
      
    // GET PATIENT'S BED
     public String getPatientBed(String patientId) {
        // Loop through all rows
        for (int row = 0; row < wardbedLayout.length; row++) {
            // Loop through all columns
            for (int column = 0; column < wardbedLayout[row].length; column++) {
                // Get the current bed
                WardBeds bed =
                        wardbedLayout[row][column];
                // Check if occupied and matches patient ID
                if (bed.isOccupied() &&
                    bed.getPatientId().equals(patientId)) {
                    // Return the bed number
                    return bed.getBedNumber();
                }
            }
        }
        // Patient has no bed
        return null;
    }// end of method
     
 // COUNT TOTAL PATIENTS
   public int getTotalPatients() {

        // Return the number of patients
        return patients.size();
    }//end of method

  // COUNT OCCUPIED BEDS
    public int getOccupiedBeds() {
        // Start the counter at zero
        int count = 0;
        // Loop through rows
        for (int row = 0; row < wardbedLayout.length; row++) {
            // Loop through columns
            for (int column = 0; column < wardbedLayout[row].length; column++) {
                // Check if bed is occupied
                if (wardbedLayout[row][column].isOccupied()) {
                    // Increase the counter
                    count++;
                }
            }
        }//en of outer for loop

        // Return the number of occupied beds
        return count;
    }//end of method

    // COUNT AVAILABLE BEDS
    public int getAvailableBeds() {
        // Total beds - occupied beds
        return 20 - getOccupiedBeds();     
    }

  // CALCULATE OCCUPANCY PERCENTAGE
    public double getOccupancyPercentage() {
        // Get number of occupied beds
        int occupied = getOccupiedBeds();
        // Clinic has 20 beds
        int totalBeds = 20;
        // Calculate percentage
        double percentage =
                (occupied * 100.0) / totalBeds;
        // Return the percentage
        return percentage;
    }

 
    
}//end of class
