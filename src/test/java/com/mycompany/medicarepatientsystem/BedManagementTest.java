
package com.mycompany.medicarepatientsystem;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author ST10542227
 */
public class BedManagementTest {
    private BedManagement manage;

    // Setup method runs before each test
    @BeforeEach
    public void setUp() {
        manage = new BedManagement();
    }


    /**
     * Test of registerPatient method, of class BedManagement.
     */
    @Test
    public void testRegisterPatient() {
        // Create a patient
        Patient patient = new Patient(
                "P001",
                "John",
                "Doe",
                "Male",
                30,
                "Flu",
                PatientCategory.INPATIENT);
         // Register the patient
        manage.registerPatient(patient);

        // Check if patient was added
        assertEquals(1, (short) manage.getTotalPatients());
        // Search for the patient
        Patient found = manage.searchPatient("P001");
        // Patient should be found
        assertNotNull(found);
        assertEquals("John", found.getFirstName());
    }

    /**
     * Test of searchPatient method, of class BedManagement.
     */
    @Test
    public void testSearchPatient() {
        // Create a referral patient
        Inpatient patient = new Inpatient(
                67,
                15,
                "P002",
                "Jane",
                "Doe",                
                "Female",
                45,
                "Heart condition",                
                PatientCategory.EMERGENCY);        
        // Register the patient
        manage.registerPatient(patient);
        // Allocate a room
        manage.allocateBed("P002");
        // Check room is occupied
        assertEquals(1, manage.getOccupiedBeds());
        // Check patient has a room
        String bed = manage.getPatientBed("P002");
        assertNotNull(bed);
        assertTrue(bed.startsWith("R"));
    }
    
      // Test regular patient cannot get room
    @Test
    public void testOutpatientPatientCannotGetBed() {
        // Create a regular patient
        Patient patient = new Patient(
                "P003",
                "Bob",
                "Smith",                
                "Male",
                25,
                "Cold",
                PatientCategory.OUTPATIENT
        );
        // Register the patient
        manage.registerPatient(patient);
        // Try to allocate a room (should fail)
        manage.allocateBed("P003");
        // No rooms should be occupied
        assertEquals(0, manage.getOccupiedBeds());
    }


    /**
     * Test of updatePatient method, of class BedManagement.
     */
    @Test
    public void testUpdatePatient() {
        System.out.println("updatePatient");
        String patientID = "";
        String firstName = "";
        String lastName = "";
        int age = 0;
        String gender = "";
        String medicalCondition = "";
        BedManagement instance = new BedManagement();
        instance.updatePatient(patientID, firstName, lastName, age, gender, medicalCondition);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of deletePatient method, of class BedManagement.
     */
    @Test
    public void testDeletePatient() {
        System.out.println("deletePatient");
        String patientId = "";
        BedManagement instance = new BedManagement();
        instance.deletePatient(patientId);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of displayAllPatients method, of class BedManagement.
     */
    @Test
    public void testDisplayAllPatients() {
        System.out.println("displayAllPatients");
        BedManagement instance = new BedManagement();
        instance.displayAllPatients();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of sortPatientsByLastName method, of class BedManagement.
     */
    @Test
    public void testSortPatientsByLastName() {
        System.out.println("sortPatientsByLastName");
        BedManagement instance = new BedManagement();
        instance.sortPatientsByLastName();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of sortPatientsById method, of class BedManagement.
     */
    @Test
    public void testSortPatientsById() {
        System.out.println("sortPatientsById");
        BedManagement instance = new BedManagement();
        instance.sortPatientsById();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of displaySortedPatients method, of class BedManagement.
     */
    @Test
    public void testDisplaySortedPatients() {
        System.out.println("displaySortedPatients");
        BedManagement instance = new BedManagement();
        instance.displaySortedPatients();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of displayPatientsById method, of class BedManagement.
     */
    @Test
    public void testDisplayPatientsById() {
        System.out.println("displayPatientsById");
        BedManagement instance = new BedManagement();
        instance.displayPatientsById();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of displayWardLayout method, of class BedManagement.
     */
    @Test
    public void testDisplayWardLayout() {
        System.out.println("displayWardLayout");
        BedManagement instance = new BedManagement();
        instance.displayWardLayout();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of displayAvailableBeds method, of class BedManagement.
     */
    @Test
    public void testDisplayAvailableBeds() {
        System.out.println("displayAvailableBeds");
        BedManagement instance = new BedManagement();
        instance.displayAvailableBeds();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of displayOccupiedBeds method, of class BedManagement.
     */
    @Test
    public void testDisplayOccupiedBeds() {
        System.out.println("displayOccupiedBeds");
        BedManagement instance = new BedManagement();
        instance.displayOccupiedBeds();
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of allocateBed method, of class BedManagement.
     */
    @Test
    public void testAllocateBed() {
        System.out.println("allocateBed");
        String patientId = "";
        BedManagement instance = new BedManagement();
        instance.allocateBed(patientId);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of releaseBed method, of class BedManagement.
     */
    @Test
    public void testReleaseBed() {
        System.out.println("releaseBed");
        String bedNumber = "";
        BedManagement instance = new BedManagement();
        instance.releaseBed(bedNumber);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of releaseBedByPatientId method, of class BedManagement.
     */
    @Test
    public void testReleaseBedByPatientId() {
        System.out.println("releaseBedByPatientId");
        String patientId = "";
        BedManagement instance = new BedManagement();
        instance.releaseBedByPatientId(patientId);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getPatientBed method, of class BedManagement.
     */
    @Test
    public void testGetPatientBed() {
        System.out.println("getPatientBed");
        String patientId = "";
        BedManagement instance = new BedManagement();
        String expResult = "";
        String result = instance.getPatientBed(patientId);
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getTotalPatients method, of class BedManagement.
     */
    @Test
    public void testGetTotalPatients() {
        System.out.println("getTotalPatients");
        BedManagement instance = new BedManagement();
        int expResult = 0;
        int result = instance.getTotalPatients();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getOccupiedBeds method, of class BedManagement.
     */
    @Test
    public void testGetOccupiedBeds() {
        System.out.println("getOccupiedBeds");
        BedManagement instance = new BedManagement();
        int expResult = 0;
        int result = instance.getOccupiedBeds();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getAvailableBeds method, of class BedManagement.
     */
    @Test
    public void testGetAvailableBeds() {
        System.out.println("getAvailableBeds");
        BedManagement instance = new BedManagement();
        int expResult = 0;
        int result = instance.getAvailableBeds();
        assertEquals(expResult, result);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }

    /**
     * Test of getOccupancyPercentage method, of class BedManagement.
     */
    @Test
    public void testGetOccupancyPercentage() {
        System.out.println("getOccupancyPercentage");
        BedManagement instance = new BedManagement();
        double expResult = 0.0;
        double result = instance.getOccupancyPercentage();
        assertEquals(expResult, result, 0);
        // TODO review the generated test code and remove the default call to fail.
        fail("The test case is a prototype.");
    }
    
}
