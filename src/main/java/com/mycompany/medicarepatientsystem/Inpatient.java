
package com.mycompany.medicarepatientsystem;

/**
 *
 * @author ST10542227
 */
public class Inpatient extends Patient{//start of class
    private int wardNumber;
    private int bedNumber;
    
    //constructer
    public Inpatient(int wardNumber, int bedNumber, String patientID, String firstName, String lastName, String gender, 
            int age, String medicalCondition,  PatientCategory category){
        super  (patientID, firstName, lastName, gender, age, medicalCondition, category);
        this.wardNumber = wardNumber;
        this.bedNumber = bedNumber;
    }
    //setters
    public void setWardNumber(int wardNumber){
        this.wardNumber = wardNumber;
    }
    public void setBeddNumber(int bedNumber){
        this.bedNumber = bedNumber;
    }
    
    //getters
    public int getWardNumber(){
        return wardNumber;
    }
    public int getBeddNumber(){
        return bedNumber;
    }
    
    //display
    @Override
    public void displayDetails(){
        System.out.println("---------------------------------------");
        System.out.println("INPATIENT DETAILS");
        System.out.println("---------------------------------------");
        //Get info from the patient class
        System.out.println("Patient ID: " + getPatientID());
        System.out.println("First Name: " + this.getFirstName());
        System.out.println("Last Name: " + this.getLastName());
        System.out.println("Gender: " + this.getGender());
        System.out.println("Age: " + this.getAge());
        System.out.println("Medical Condition: " + this.getMedicalCondition());
        System.out.println("Patient Category: " + this.getCategory());
        //display inpatient details
        System.out.println("Ward Number: " + this.wardNumber);
        System.out.println("Bed Number: " + this.bedNumber);
        System.out.println("---------------------------------------");
    }
}//end of class
