import java.util.*;

// Custom Exception for domain-specific errors
class BookingException extends Exception {
    public BookingException(String message) {
        super(message);
    }
}

public class UseCase9ErrorHandlingValidation {
    private static Map<String, Integer> inventory = new HashMap<>();

    public static void main(String[] args) {
        // Initialize Inventory
        inventory.put("Deluxe", 1);
        inventory.put("Standard", 2);

        System.out.println("--- Book My Stay: Use Case 9 (Error Handling & Validation) ---");
        System.out.println("Current Inventory: " + inventory + "\n");

        // Test Cases: Mix of valid and invalid requests
        processRequest("Alice", "Deluxe");   // Valid
        processRequest("Bob", "Penthouse");  // Invalid: Non-existent room type
        processRequest("Charlie", "Deluxe"); // Invalid: Out of stock (Fail-Fast)
        processRequest("", "Standard");      // Invalid: Missing guest name

        System.out.println("\nFinal Inventory State: " + inventory);
        System.out.println("System Status: Stable and running.");
    }

    /**
     * Core processing method with Guard Clauses and Validation
     */
    public static void processRequest(String guestName, String roomType) {
        try {
            System.out.println("Attempting booking for: " + (guestName.isEmpty() ? "Unknown" : guestName) + "...");

            // 1. Validate Input (Guard Clause)
            if (guestName == null || guestName.trim().isEmpty()) {
                throw new BookingException("Validation Failed: Guest name cannot be empty.");
            }

            // 2. Validate Room Type Existence
            if (!inventory.containsKey(roomType)) {
                throw new BookingException("Validation Failed: Room type '" + roomType + "' does not exist.");
            }

            // 3. Validate Inventory Availability (Guarding State)
            if (inventory.get(roomType) <= 0) {
                throw new BookingException("Availability Failed: No " + roomType + " rooms left in stock.");
            }

            // 4. Update State only if all validations pass
            inventory.put(roomType, inventory.get(roomType) - 1);
            System.out.println("SUCCESS: Room allocated to " + guestName + ".");

        } catch (BookingException e) {
            // 5. Graceful Failure Handling
            System.err.println("ERROR: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("CRITICAL ERROR: An unexpected system failure occurred.");
        }
        System.out.println("--------------------------------------------------");
    }
}