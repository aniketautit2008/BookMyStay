import java.util.*;

// Reservation class
class Reservation {
    String guestName;
    String roomType;
    String roomId;

    public Reservation(String guestName, String roomType, String roomId) {
        this.guestName = guestName;
        this.roomType = roomType;
        this.roomId = roomId;
    }

    @Override
    public String toString() {
        return guestName + " | " + roomType + " | " + roomId;
    }
}

// Booking History (stores data)
class BookingHistory {
    private List<Reservation> history = new ArrayList<>();

    public void addReservation(Reservation r) {
        history.add(r);
    }

    public List<Reservation> getAllReservations() {
        return history; // read-only usage expected
    }
}

// Reporting Service
class BookingReportService {

    public void generateReport(List<Reservation> reservations) {

        System.out.println("\n=== Booking Report ===\n");

        Map<String, Integer> roomCount = new HashMap<>();

        for (Reservation r : reservations) {
            roomCount.put(r.roomType,
                    roomCount.getOrDefault(r.roomType, 0) + 1);
        }

        // Display report
        for (String type : roomCount.keySet()) {
            System.out.println(type + " Bookings: " + roomCount.get(type));
        }

        System.out.println("\nTotal Bookings: " + reservations.size());
    }
}

// Main class
public class Main{

    public static void main(String[] args) {

        System.out.println("=== Book My Stay App ===");

        // Step 1: Booking history
        BookingHistory history = new BookingHistory();

        // Step 2: Add confirmed bookings
        history.addReservation(new Reservation("Aniket", "Deluxe", "DE-101"));
        history.addReservation(new Reservation("Rahul", "Suite", "SU-201"));
        history.addReservation(new Reservation("Priya", "Deluxe", "DE-102"));
        history.addReservation(new Reservation("Neha", "Standard", "ST-301"));

        // Step 3: Display all bookings (chronological)
        System.out.println("\nBooking History:\n");
        for (Reservation r : history.getAllReservations()) {
            System.out.println(r);
        }

        // Step 4: Generate report
        BookingReportService reportService = new BookingReportService();
        reportService.generateReport(history.getAllReservations());

        System.out.println("\n(Reporting completed without modifying history)");
    }
}