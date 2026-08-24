package com.mycompany.medicarepatientsystem;

/**
 *
 * @author ST10542227
 */
public class WardBeds {//start of class
    //private fields to demontsrate information hiding
    private String bedNumber;
    private boolean occupied;
    private String patientId;
    
    //constructor

    public WardBeds(String bedNumber) {
        this.bedNumber = bedNumber;
        this.occupied = false;
        this.patientId = "";
    }
    
    //setter for room number

    public void setBednumber(String bedNumber) {
        this.bedNumber = bedNumber;
    }
    
    //getter for room number
    public String getBedNumber() {
        return bedNumber;
    }
    
    public boolean isOccupied(){
        return occupied;
    }
    
    //get the patient id for the bed
    public String getPatientId (){
        return patientId;
    }
    
    //give a bed to a patient
    public void allocateBed (String patientId){
        //storing the patient's ID
        this.patientId = patientId;
        
        //changing bed status to occupied
        this.occupied = true;
    }
    
    //release the bed
    public void releaseBed(){
       //remove the patient's Id and change the bed status 
       this.patientId = "";
       this.occupied = false;
    }
 
    //Display bed information
    public void displayBed() {//start of display method
    //Check bed status not available
    if(occupied == true){
        System.out.println(bedNumber + "- Occupied - Patient" + patientId);
    }else {
        //bed status available
        System.out.println(bedNumber + "- Available");
    }
}//end of display method
    
            
}//end of class
