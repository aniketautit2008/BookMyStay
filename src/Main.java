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

// Cancellation Service
class CancellationService {

    private Map<String, Integer> inventory;
    private Map<String, Reservation> activeBookings;
    private Stack<String> rollbackStack;

    public CancellationService(Map<String, Integer> inventory,
                               Map<String, Reservation> activeBookings) {
        this.inventory = inventory;
        this.activeBookings = activeBookings;
        this.rollbackStack = new Stack<>();
    }

    public void cancelBooking(String roomId) {

        // Step 1: Validate existence
        if (!activeBookings.containsKey(roomId)) {
            System.out.println("Cancellation Failed: Booking not found for Room ID " + roomId);
            return;
        }

        // Step 2: Get reservation
        Reservation r = activeBookings.get(roomId);

        // Step 3: Push to rollback stack
        rollbackStack.push(roomId);

        // Step 4: Restore inventory
        inventory.put(r.roomType, inventory.get(r.roomType) + 1);

        // Step 5: Remove booking
        activeBookings.remove(roomId);

        System.out.println("Cancellation successful for " + r.guestName + " (" + roomId + ")");
    }

    public void showRollbackStack() {
        System.out.println("\nRollback Stack (Recent Cancellations): " + rollbackStack);
    }
}

// Main Class
public class Main {

    public static void main(String[] args) {

        System.out.println("=== Book My Stay App ===");

        // Inventory
        Map<String, Integer> inventory = new HashMap<>();
        inventory.put("Deluxe", 1);
        inventory.put("Suite", 0);

        // Active Bookings
        Map<String, Reservation> bookings = new HashMap<>();

        bookings.put("DE-101", new Reservation("Aniket", "Deluxe", "DE-101"));
        bookings.put("SU-201", new Reservation("Rahul", "Suite", "SU-201"));

        // Cancellation Service
        CancellationService service = new CancellationService(inventory, bookings);

        // Attempt cancellations
        service.cancelBooking("DE-101");  // valid
        service.cancelBooking("XX-999");  // invalid
        service.cancelBooking("SU-201");  // valid

        // Display final state
        System.out.println("\nUpdated Inventory:");
        for (String type : inventory.keySet()) {
            System.out.println(type + " → " + inventory.get(type));
        }

        System.out.println("\nActive Bookings:");
        System.out.println(bookings);

        service.showRollbackStack();

        System.out.println("\n(System rollback completed safely)");
    }
}

