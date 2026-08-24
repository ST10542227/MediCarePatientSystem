
package com.mycompany.medicarepatientsystem;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 *
 * @author Student
 */
public class WardBedsTest {
    
   
 // Test consultation room allocation
    @Test
    public void testRoomAllocation() {

        // Create a consultation room
        WardBeds beds =
                new WardBeds("B01");
        // A new room should be available
        assertFalse(beds.isOccupied());

        // Allocate the room to patient P001
        room.allocateRoom("P001");

        // Room should now be occupied
        assertTrue(room.isOccupied());

        // Patient ID should be stored
        assertEquals("P001", room.getPatientId());
    }

    // Test consultation room release
    @Test
    public void testRoomRelease() {

        // Create a consultation room
        ConsultationRoom room =
                new ConsultationRoom("R02");

        // Allocate the room
        room.allocateRoom("P002");

        // Room should be occupied
        assertTrue(room.isOccupied());

        // Release the room
        room.releaseRoom();

        // Room should be available again
        assertFalse(room.isOccupied());

        // Patient ID should be cleared
        assertEquals("", room.getPatientId());
    }
}