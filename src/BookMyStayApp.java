import java.util.*;

// Model class for a Thread-based Guest
class GuestTask implements Runnable {
    private String name;
    private BookingSystem system;
    private String requestedType;

    public GuestTask(String name, BookingSystem system, String requestedType) {
        this.name = name;
        this.system = system;
        this.requestedType = requestedType;
    }

    @Override
    public void run() {
        // Simulate a slight delay in request arrival
        try { Thread.sleep((long) (Math.random() * 100)); } catch (InterruptedException e) {}
        system.processBooking(name, requestedType);
    }
}

// Shared Resource Controller
class BookingSystem {
    private Map<String, Integer> inventory = new HashMap<>();
    private Set<String> assignedRooms = new HashSet<>();
    private int roomCounter = 101;

    public BookingSystem() {
        inventory.put("Deluxe", 2); // Only 2 rooms available for many threads
    }

    // Critical Section: Synchronized ensures thread safety
    public synchronized void processBooking(String guest, String type) {
        System.out.println("Thread [" + Thread.currentThread().getName() + "] processing for " + guest);

        Integer count = inventory.get(type);
        if (count != null && count > 0) {
            // Simulate processing time within the lock
            String roomID = type.toUpperCase() + "-" + (roomCounter++);

            // Atomic Update
            inventory.put(type, count - 1);
            assignedRooms.add(roomID);

            System.out.println(" >> SUCCESS: " + guest + " secured " + roomID + ". (Remaining: " + (count - 1) + ")");
        } else {
            System.out.println(" >> FAILED: No " + type + " rooms left for " + guest);
        }
    }

    public void displayFinalState() {
        System.out.println("\n--- Final System Audit ---");
        System.out.println("Remaining Inventory: " + inventory);
        System.out.println("Total Rooms Assigned: " + assignedRooms.size());
        System.out.println("Assigned IDs: " + assignedRooms);
    }
}

public class BookMyStayApp {
    public static void main(String[] args) {
        System.out.println("--- Book My Stay: Use Case 11 (Thread Safety Simulation) ---");
        BookingSystem sharedSystem = new BookingSystem();

        // Simulate 5 guests competing for 2 Deluxe rooms
        Thread t1 = new Thread(new GuestTask("Alice", sharedSystem, "Deluxe"), "Thread-1");
        Thread t2 = new Thread(new GuestTask("Bob", sharedSystem, "Deluxe"), "Thread-2");
        Thread t3 = new Thread(new GuestTask("Charlie", sharedSystem, "Deluxe"), "Thread-3");
        Thread t4 = new Thread(new GuestTask("Diana", sharedSystem, "Deluxe"), "Thread-4");
        Thread t5 = new Thread(new GuestTask("Edward", sharedSystem, "Deluxe"), "Thread-5");

        // Fire all requests simultaneously
        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();

        // Wait for all threads to finish
        try {
            t1.join(); t2.join(); t3.join(); t4.join(); t5.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        sharedSystem.displayFinalState();
    }
}