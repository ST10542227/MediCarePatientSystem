
package com.mycompany.medicarepatientsystem;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author ST10542227
 */
public class WardBedsTest {
    
   
 // Test consultation bed allocation
    @Test
    public void testBedAllocation() {
        // Create a consultation bed
        WardBeds beds = new WardBeds("B01");
        // A new bed should be available
        assertFalse(beds.isOccupied());
        // Allocate the bed to patient P001
        beds.allocateBed("P001");
        // Bed should now be occupied
        assertTrue(beds.isOccupied());
        // Patient ID should be stored
        assertEquals("P001", beds.getPatientId());
    }

    // Test consultation bed release
    @Test
    public void testBedRelease() {
        // Create a consultation bed
        WardBeds beds = new WardBeds("B02");
        // Allocate the bed
        beds.allocateBed("P002");
        // Bed should be occupied
        assertTrue(beds.isOccupied());
        // Release the bed
        beds.releaseBed();
        // Bed should be available again
        assertFalse(beds.isOccupied());
        // Patient ID should be cleared
        assertEquals("", beds.getPatientId());
    }
}