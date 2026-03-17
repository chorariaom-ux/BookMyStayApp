import java.io.*;
import java.util.*;

// Model must implement Serializable to be saved to a file
class BookingRecord implements Serializable {
    private static final long serialVersionUID = 1L;
    String guestName;
    String roomType;

    public BookingRecord(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }

    @Override
    public String toString() {
        return guestName + " (" + roomType + ")";
    }
}

public class BookMyStayApp{
    private static final String STORAGE_FILE = "hotel_state.dat";

    // System State
    private static Map<String, Integer> inventory = new HashMap<>();
    private static List<BookingRecord> history = new ArrayList<>();

    public static void main(String[] args) {
        System.out.println("--- Book My Stay: Use Case 12 (Data Persistence) ---");

        // 1. System Startup: Try to recover state
        loadState();

        // 2. Simulate Business Activity if the system is empty
        if (history.isEmpty()) {
            System.out.println("No previous state found. Initializing new data...");
            inventory.put("Deluxe", 5);
            inventory.put("Standard", 10);

            // Add a test booking
            history.add(new BookingRecord("Alice", "Deluxe"));
            inventory.put("Deluxe", inventory.get("Deluxe") - 1);
            System.out.println("New booking recorded for Alice.");
        } else {
            System.out.println("Continuing from recovered state.");
        }

        // Display current state
        System.out.println("Current Inventory: " + inventory);
        System.out.println("Current History: " + history);

        // 3. System Shutdown: Save state
        saveState();

        System.out.println("\nHint: Run the program again to see the data persist!");
    }

    // Convert Objects to File (Serialization)
    private static void saveState() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(STORAGE_FILE))) {
            oos.writeObject(inventory);
            oos.writeObject(history);
            System.out.println("\nSUCCESS: System state serialized to " + STORAGE_FILE);
        } catch (IOException e) {
            System.err.println("ERROR: Could not save state: " + e.getMessage());
        }
    }

    // Restore Objects from File (Deserialization)
    @SuppressWarnings("unchecked")
    private static void loadState() {
        File file = new File(STORAGE_FILE);
        if (!file.exists()) {
            System.out.println("Startup: No persistence file found. Starting fresh.");
            return;
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(STORAGE_FILE))) {
            inventory = (Map<String, Integer>) ois.readObject();
            history = (List<BookingRecord>) ois.readObject();
            System.out.println("SUCCESS: System state recovered from " + STORAGE_FILE);
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("WARNING: Persistence file corrupted or incompatible. Starting fresh.");
        }
    }
}