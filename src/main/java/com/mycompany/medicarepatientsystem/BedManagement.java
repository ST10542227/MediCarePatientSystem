
package com.mycompany.medicarepatientsystem;

import java.util.ArrayList;

/**
 *
    String [][] occupied = new String [4][5];
    boolean [][] bedOccupied;
 * @author ST10542227
 */
public class BedManagement {
    private String [][] wardbedLayout = new String [4][5];
   // array list to store patient details
    ArrayList <Patient> patients ;
   
    
    public BedManagement(){
        patients = new ArrayList <Patient> ();
        //bedPatientId = new String [20];//total beds
        wardbedLayout = new String [4][5];
        
        //create 20 beds
        createBeds();
    }
 
    //create beds method
    public void createBeds(){
    //number from 1
    int bedNumber = 1;
    
    //outer loop to move through the rows and inner loop to move through the columns
    for(int row =0; row < bed)
}
     //method to initialised the bed codes
   /* public void initializeBeds(){//start of initialising method
        int bedNumber = 1;
        for (int row =0; row< 10; row++) {//start outer for loop
            for(int col = 0; col < 5; col++){//start inner for loop
                if (bedNumber < 10){//start if
                    beds[row][col] = "BO" + bedNumber;
                }//end if 
                else{//start else
                    beds [row][col] = "B" + bedNumber;
                }//end Else
                bedOccupied [4][5] = false;
                bedNumber++;
            }//end inner for loop
        }//end outer for loop
    }//end initialising method
    
   //creating room index method
    public int getBedIndex(String bedcode){
        for(int row = 0; row < 4; row++){//start outer for loop
            for (int col = 0; col < 5; col++){//start inner for loop
                if(beds [row][col].equalsIgnoreCase(bedcode)){
                    return (row*5) + col;
                }
            }//end of inner for loop
        }//end of outer for loop
        return -1; //room not found
    }//end of get method 
   
    //creating method FOR REGISTERED patients
    public void registeredPatient(Patient patient){//start of registered method
        Patient existing = findPatientById(patient.getPatientID());
        if(existing != null){
        System.out.println("Patient ID alreday exists");
        return;
        }
        patients.add(patient);
        System.out.println("Patient is registered or added successfully ");
        
    }//end of method
    public Patient findPatientById (String patiendId){
        for (int i = 0; i < 10; i++){//start for loop
            Patient found_patient = patients.get(i);
            return found_patient; //patient is found
        }//end for loop
        return null;
    }//end of registered method  
    */
}//end of class
