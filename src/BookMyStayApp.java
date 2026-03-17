import java.util.*;

// Model class for Add-On Services
class Service {
    String name;
    double price;

    public Service(String name, double price) {
        this.name = name;
        this.price = price;
    }

    @Override
    public String toString() {
        return name + " ($" + price + ")";
    }
}

public class BookMyStayApp {
    public static void main(String[] args) {
        // 1. Data Structures
        // Maps a Reservation ID to a List of selected services
        Map<String, List<Service>> addonManager = new HashMap<>();

        // 2. Define Available Services
        Service wifi = new Service("High-Speed WiFi", 15.0);
        Service breakfast = new Service("Buffet Breakfast", 25.0);
        Service spa = new Service("Spa Treatment", 50.0);
        Service lateCheckout = new Service("Late Check-out", 20.0);

        System.out.println("--- Book My Stay: Use Case 7 (Add-On Services) ---");

        // 3. Simulating Guest Selections for Confirmed Reservations
        // Guest: Alice (Room: DELUXE-101)
        String aliceResId = "DELUXE-101";
        addonManager.put(aliceResId, new ArrayList<>());
        addonManager.get(aliceResId).add(wifi);
        addonManager.get(aliceResId).add(breakfast);

        // Guest: Bob (Room: STANDARD-102)
        String bobResId = "STANDARD-102";
        addonManager.put(bobResId, new ArrayList<>());
        addonManager.get(bobResId).add(breakfast);
        addonManager.get(bobResId).add(lateCheckout);
        addonManager.get(bobResId).add(spa);

        // 4. Processing and Cost Aggregation
        displayAddonReport("Alice", aliceResId, addonManager.get(aliceResId));
        displayAddonReport("Bob", bobResId, addonManager.get(bobResId));

        System.out.println("\nStatus: Add-ons processed without affecting core room inventory.");
    }

    private static void displayAddonReport(String guest, String resId, List<Service> services) {
        System.out.println("\nAdd-on Report for " + guest + " (ID: " + resId + "):");
        double totalExtra = 0;

        if (services == null || services.isEmpty()) {
            System.out.println(" - No additional services selected.");
        } else {
            for (Service s : services) {
                System.out.println(" + " + s);
                totalExtra += s.price;
            }
        }
        System.out.println("Total Additional Charges: $" + totalExtra);
    }
}