import java.util.*;

// Model representing a finalized booking record
class BookingRecord {
    String guestName;
    String roomID;
    String roomType;
    double totalCost;

    public BookingRecord(String guestName, String roomID, String roomType, double totalCost) {
        this.guestName = guestName;
        this.roomID = roomID;
        this.roomType = roomType;
        this.totalCost = totalCost;
    }

    @Override
    public String toString() {
        return String.format("| %-10s | %-12s | %-10s | $%7.2f |",
                guestName, roomID, roomType, totalCost);
    }
}

public class BookMyStayApp{
    public static void main(String[] args) {
        // 1. Data Structure: The History Log (Chronological List)
        List<BookingRecord> bookingHistory = new ArrayList<>();

        System.out.println("--- Book My Stay: Use Case 8 (Booking History & Reporting) ---");

        // 2. Simulating the movement of confirmed data into history
        // In a real app, these come from Use Case 6 and 7 after confirmation
        bookingHistory.add(new BookingRecord("Alice", "DELUXE-101", "Deluxe", 190.00));
        bookingHistory.add(new BookingRecord("Bob", "STANDARD-102", "Standard", 110.00));
        bookingHistory.add(new BookingRecord("Charlie", "DELUXE-103", "Deluxe", 150.00));

        // 3. Generating the Administrative Report
        generateReport(bookingHistory);

        System.out.println("\nStatus: Audit trail maintained. System ready for long-term persistence logic.");
    }

    private static void generateReport(List<BookingRecord> history) {
        System.out.println("\n================= ADMINISTRATIVE BOOKING REPORT =================");
        System.out.println("| Guest Name | Room ID      | Room Type  | Total Cost |");
        System.out.println("---------------------------------------------------------------");

        double revenue = 0;
        int deluxeCount = 0;
        int standardCount = 0;

        for (BookingRecord record : history) {
            System.out.println(record);
            revenue += record.totalCost;

            if (record.roomType.equalsIgnoreCase("Deluxe")) deluxeCount++;
            else if (record.roomType.equalsIgnoreCase("Standard")) standardCount++;
        }

        System.out.println("---------------------------------------------------------------");
        System.out.println("Total Bookings: " + history.size());
        System.out.println("Room Breakdown: Deluxe (" + deluxeCount + "), Standard (" + standardCount + ")");
        System.out.printf("Total Revenue Generated: $%.2f\n", revenue);
        System.out.println("===============================================================");
    }
}