import java.util.*;

public class BookMyStayApp{
    // Shared system state
    private static Map<String, Integer> inventory = new HashMap<>();
    private static Map<String, String> activeBookings = new HashMap<>(); // Guest -> RoomID
    private static Stack<String> releasedRoomIDs = new Stack<>(); // LIFO Rollback

    public static void main(String[] args) {
        // 1. Initial State (Setup from previous use cases)
        inventory.put("Deluxe", 0); // All booked
        activeBookings.put("Alice", "DELUXE-101");
        activeBookings.put("Charlie", "DELUXE-102");

        System.out.println("--- Book My Stay: Use Case 10 (Cancellation & Rollback) ---");
        System.out.println("Initial Inventory: " + inventory);
        System.out.println("Active Bookings: " + activeBookings);
        System.out.println("--------------------------------------------------");

        // 2. Perform Cancellations
        cancelBooking("Alice", "Deluxe");   // Valid cancellation
        cancelBooking("Eve", "Standard");    // Invalid: No such guest
        cancelBooking("Alice", "Deluxe");   // Invalid: Already cancelled

        // 3. Final State Report
        System.out.println("\n--- Final System State ---");
        System.out.println("Updated Inventory: " + inventory);
        System.out.println("Remaining Bookings: " + activeBookings);
        System.out.println("Rooms available in Rollback Stack: " + releasedRoomIDs);
    }

    /**
     * Handles the reversal of booking state
     */
    public static void cancelBooking(String guestName, String roomType) {
        System.out.println("Attempting cancellation for: " + guestName + "...");

        // Step 1: Validation
        if (!activeBookings.containsKey(guestName)) {
            System.err.println("ERROR: No active booking found for " + guestName);
            return;
        }

        // Step 2: Record Room ID for Rollback (Stack)
        String roomID = activeBookings.remove(guestName);
        releasedRoomIDs.push(roomID);

        // Step 3: Inventory Restoration
        inventory.put(roomType, inventory.getOrDefault(roomType, 0) + 1);

        // Step 4: Consistency check output
        System.out.println("SUCCESS: " + guestName + " cancelled " + roomID + ".");
        System.out.println("Inventory for " + roomType + " incremented to " + inventory.get(roomType));
        System.out.println("--------------------------------------------------");
    }
}