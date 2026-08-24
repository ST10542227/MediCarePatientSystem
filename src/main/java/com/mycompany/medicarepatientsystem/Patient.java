
package com.mycompany.medicarepatientsystem;

/**
 *
 * @author ST10542227
 */
public class Patient {
     private String patientID;
    private String firstName;
    private String lastName;
    private String gender;
    private int age;
    private String medicalCondition;
    private PatientCategory category ;
    
   //constructors
    public Patient(String patientID, String firstName, String lastName, String gender, 
            int age, String medicalCondition,  PatientCategory category){
    this.patientID = patientID;
    this.firstName = firstName;
    this.lastName = lastName;
    this.gender = gender;
    this.age = age;
    this.medicalCondition = medicalCondition;
    this.category = category;   
}//end of constructer
    
//setters
    public void setPatientID(String patientID){
        this.patientID = patientID;
    }
    public void setFirstName(String firstName){
        this.firstName = firstName;
    }
    public void setLastName(String lastName){
        this.lastName = lastName;
    }
    public void setGender (String gender){
        this.gender = gender;
    }
    public void setAge(int age){
        this.age = age;
    }
    public void setMedicalCondition(String medicalCondition){
        this.medicalCondition = medicalCondition;
    }
    public void setCategory (PatientCategory category){
        this.category = category;
    }
//getters
    public String getPatientID( ){
        return patientID;
    }
    public String getFirstName(){
        return firstName;
    }
    public String getLastName(){
        return lastName;
    }
    public String getGender (){
        return gender;
    }
    public int getAge(){
        return age;
    }
    public String getMedicalCondition(){
        return medicalCondition;
    }
    public PatientCategory getCategory (){
        return category;
    }
//display
public void displayDetails() {
     System.out.println("********************************************************");
     System.out.println("=====PATIENT DETAILS=====");
     System.out.println("********************************************************");
     System.out.println("Patient ID: " + this.patientID);
     System.out.println("First Name: " + this.firstName);
     System.out.println("Last Name: " + this.lastName);
     System.out.println("Gender: " + this.gender);
     System.out.println("Age: " + this.age);
     System.out.println("Medical Condition: " + this.medicalCondition);
     System.out.println("Patient Category: " + this.category);
     System.out.println("********************************************************");
}    
    
}
