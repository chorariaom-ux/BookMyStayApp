import java.util.LinkedList;
import java.util.Queue;

// Model class representing a Guest's intent to book
class Reservation {
    private String guestName;
    private String roomType;

    public Reservation(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }

    @Override
    public String toString() {
        return "Reservation{Guest: '" + guestName + "', Room: '" + roomType + "'}";
    }
}

public class BookMyStayApp {
    public static void main(String[] args) {
        // Initialize the Booking Request Queue using FIFO principle
        Queue<Reservation> bookingQueue = new LinkedList<>();

        System.out.println("--- Book My Stay: Phase 5 (Request Intake) ---");

        // 1. Accepting Booking Requests (Simulating peak demand)
        System.out.println("Receiving incoming booking requests...");

        bookingQueue.add(new Reservation("Alice", "Deluxe"));
        bookingQueue.add(new Reservation("Bob", "Standard"));
        bookingQueue.add(new Reservation("Charlie", "Suite"));
        bookingQueue.add(new Reservation("Diana", "Deluxe"));

        // 2. Displaying the Queue State
        // Note: No inventory is changed yet, we are just ordering the requests.
        System.out.println("\nCurrent Queue Size: " + bookingQueue.size());
        System.out.println("Requests waiting for processing (in arrival order):");

        for (Reservation res : bookingQueue) {
            System.out.println(" >> " + res);
        }

        // 3. Preparing for Allocation (FIFO Demo)
        System.out.println("\n--- Processing Preview ---");
        if (!bookingQueue.isEmpty()) {
            System.out.println("Next request to be processed: " + bookingQueue.peek());
            System.out.println("Fairness Check: Alice was first to arrive, so Alice is head of queue.");
        }

        System.out.println("\nStatus: Requests stored successfully. System ready for Use Case 6 (Allocation).");
    }
}