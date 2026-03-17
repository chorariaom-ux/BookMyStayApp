import java.util.*;

// Model class representing a Guest's Reservation
class Reservation {
    String guestName;
    String roomType;

    public Reservation(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }

    @Override
    public String toString() {
        return "[" + guestName + " | " + roomType + "]";
    }
}

public class BookMyStayApp {
    public static void main(String[] args) {
        // 1. Setup Data Structures
        Queue<Reservation> bookingQueue = new LinkedList<>();
        Map<String, Integer> inventory = new HashMap<>();
        // Set prevents double-booking by ensuring Room IDs are unique
        Map<String, Set<String>> allocatedRooms = new HashMap<>();

        // Initialize Inventory
        inventory.put("Deluxe", 2);
        inventory.put("Standard", 1);

        // Initialize Allocation Sets for each type
        allocatedRooms.put("Deluxe", new HashSet<>());
        allocatedRooms.put("Standard", new HashSet<>());

        // 2. Mocking Incoming Requests from Use Case 5
        bookingQueue.add(new Reservation("Alice", "Deluxe"));
        bookingQueue.add(new Reservation("Bob", "Standard"));
        bookingQueue.add(new Reservation("Charlie", "Deluxe")); // Last Deluxe room
        bookingQueue.add(new Reservation("Diana", "Deluxe"));  // Should fail (No inventory)

        System.out.println("--- Book My Stay: Use Case 6 (Allocation Service) ---");
        System.out.println("Initial Inventory: " + inventory);
        System.out.println("Processing Queue...\n");

        // 3. Processing the Queue (FIFO)
        int roomCounter = 101;
        while (!bookingQueue.isEmpty()) {
            Reservation request = bookingQueue.poll();
            String type = request.roomType;

            System.out.print("Processing " + request + ": ");

            // Check Availability
            if (inventory.containsKey(type) && inventory.get(type) > 0) {
                // Generate Unique Room ID
                String roomID = type.toUpperCase() + "-" + roomCounter++;

                // Atomic-like Operation: Update Set and Decrement Inventory
                allocatedRooms.get(type).add(roomID);
                inventory.put(type, inventory.get(type) - 1);

                System.out.println("CONFIRMED. Assigned Room: " + roomID);
            } else {
                System.out.println("REJECTED. No " + type + " rooms available.");
            }
        }

        // 4. Final System State
        System.out.println("\n--- Final Allocation Report ---");
        allocatedRooms.forEach((type, rooms) -> {
            System.out.println(type + " Rooms Assigned: " + rooms);
        });
        System.out.println("Remaining Inventory: " + inventory);
    }
}