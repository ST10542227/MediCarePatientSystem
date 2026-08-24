
package com.mycompany.medicarepatientsystem;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Student
 */
public class PatientTest {
    
   
    
     // This test checks whether a Patient
    // object is created correctly
    @Test
    public void testPatientCreation() {

        // Create a Patient object
        Patient patient = new Patient(
                "P001",
                "John",
                "Smith",
                "Male",
                 30,
                "Flu",
                PatientCategory.INPATIENT
        );

        // Check Patient ID
        assertEquals(
                "P001",
                patient.getPatientID());

        // Check first name
        assertEquals(
                "John",
                patient.getFirstName());

        // Check last name
        assertEquals(
                "Smith",
                patient.getLastName());

        // Check age
        assertEquals(
                30,
                patient.getAge());

        // Check category
        assertEquals(
                PatientCategory.OUTPATIENT,
                patient.getCategory());
    }

    // Test ReferralPatient creation
    @Test
    public void testReferralPatientCreation() {

        // Create a ReferralPatient object
        Inpatient patient = new Inpatient(
                28,
                5,
                "P002",
                "Jane",
                "Doe",               
                "Female",
                45,
                "Heart condition",
                 PatientCategory.INPATIENT
        );

        // Check Patient ID
        assertEquals(
                "P002",
                patient.getPatientID());

        // Check first name
        assertEquals(
                "Jane",
                patient.getFirstName());

        // Check last name
        assertEquals(
                "Doe",
                patient.getLastName());

        // Check category (should be REFERRAL)
        assertEquals(
                PatientCategory.INPATIENT,
                patient.getCategory());

        // Check referral-specific attributes
        assertEquals(
                "45",
                patient.getWardNumber());

        assertEquals(
                "7",
                patient.getBeddNumber());
    }
    
}
