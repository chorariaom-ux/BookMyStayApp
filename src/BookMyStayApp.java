import java.util.HashMap;
import java.util.Map;

/*
 * Use Case 4
 * Room Search & Availability Check
 * Demonstrates read-only access to inventory
 */

// Room Domain Model
class Room {
    private String type;
    private double price;
    private String amenities;

    public Room(String type, double price, String amenities) {
        this.type = type;
        this.price = price;
        this.amenities = amenities;
    }

    public String getType() {
        return type;
    }

    public double getPrice() {
        return price;
    }

    public String getAmenities() {
        return amenities;
    }
}

// Inventory Class (State Holder)
class RoomInventory {

    private HashMap<String, Integer> inventory;

    public RoomInventory() {
        inventory = new HashMap<>();
    }

    public void addRoomType(String roomType, int count) {
        inventory.put(roomType, count);
    }

    // Read-only availability access
    public int getAvailability(String roomType) {
        return inventory.getOrDefault(roomType, 0);
    }

    public Map<String, Integer> getAllAvailability() {
        return inventory;
    }
}

// Search Service (Read-only logic)
class SearchService {

    public void searchAvailableRooms(RoomInventory inventory, Map<String, Room> roomCatalog) {

        System.out.println("Available Rooms:\n");

        for (String type : roomCatalog.keySet()) {

            int available = inventory.getAvailability(type);

            // Defensive check to filter unavailable rooms
            if (available > 0) {

                Room room = roomCatalog.get(type);

                System.out.println("Room Type: " + room.getType());
                System.out.println("Price: $" + room.getPrice());
                System.out.println("Amenities: " + room.getAmenities());
                System.out.println("Available Rooms: " + available);
                System.out.println("-----------------------------");
            }
        }
    }
}

// Main Setup Class
public class BookMyStayApp {

    public static void main(String[] args) {

        // Step 1: Initialize inventory
        RoomInventory inventory = new RoomInventory();

        inventory.addRoomType("Standard", 5);
        inventory.addRoomType("Deluxe", 3);
        inventory.addRoomType("Suite", 0); // unavailable

        // Step 2: Create room catalog (domain objects)
        HashMap<String, Room> roomCatalog = new HashMap<>();

        roomCatalog.put("Standard", new Room("Standard", 100.0, "WiFi, TV"));
        roomCatalog.put("Deluxe", new Room("Deluxe", 180.0, "WiFi, TV, Mini Bar"));
        roomCatalog.put("Suite", new Room("Suite", 300.0, "WiFi, TV, Mini Bar, Living Area"));

        // Step 3: Guest performs search
        SearchService searchService = new SearchService();

        searchService.searchAvailableRooms(inventory, roomCatalog);
    }
}