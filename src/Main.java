import java.util.*;

// Custom Exception
class InvalidBookingException extends Exception {
    public InvalidBookingException(String message) {
        super(message);
    }
}

// Reservation Class
class Reservation {
    String guestName;
    String roomType;

    public Reservation(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }
}

// Inventory Service
class InventoryService {
    private Map<String, Integer> inventory = new HashMap<>();

    public InventoryService() {
        inventory.put("Deluxe", 2);
        inventory.put("Suite", 1);
        inventory.put("Standard", 0); // intentionally zero
    }

    public void validateAndReserve(Reservation r) throws InvalidBookingException {

        // Step 1: Validate room type
        if (!inventory.containsKey(r.roomType)) {
            throw new InvalidBookingException("Invalid Room Type: " + r.roomType);
        }

        // Step 2: Check availability
        int available = inventory.get(r.roomType);

        if (available <= 0) {
            throw new InvalidBookingException("No rooms available for: " + r.roomType);
        }

        // Step 3: Reserve (safe update)
        inventory.put(r.roomType, available - 1);

        System.out.println("Booking confirmed for " + r.guestName + " in " + r.roomType);
    }

    public void displayInventory() {
        System.out.println("\nCurrent Inventory:");
        for (String type : inventory.keySet()) {
            System.out.println(type + " → " + inventory.get(type));
        }
    }
}

// Main Class
public class Main {

    public static void main(String[] args) {

        System.out.println("=== Book My Stay App ===");

        InventoryService service = new InventoryService();

        // Test Inputs
        List<Reservation> requests = Arrays.asList(
                new Reservation("Aniket", "Deluxe"),   // valid
                new Reservation("Rahul", "Standard"),  // no availability
                new Reservation("Priya", "Suite"),     // valid
                new Reservation("Neha", "Premium")     // invalid type
        );

        for (Reservation r : requests) {
            try {
                service.validateAndReserve(r);
            } catch (InvalidBookingException e) {
                System.out.println("Booking Failed: " + e.getMessage());
            }
        }

        service.displayInventory();

        System.out.println("\n(System continues running safely)");
    }
}