import java.util.*;

// Room class (Domain Model)
class Room {
    String type;
    double price;

    public Room(String type, double price) {
        this.type = type;
        this.price = price;
    }

    public void displayDetails() {
        System.out.println("Room Type: " + type + " | Price: ₹" + price);
    }
}

// Inventory class (State Holder)
class RoomInventory {
    private Map<String, Integer> availability = new HashMap<>();

    public void addRoom(String type, int count) {
        availability.put(type, count);
    }

    public Map<String, Integer> getAvailability() {
        return availability; // read-only usage expected
    }
}

// Main class
public class Main {

    public static void main(String[] args) {

        System.out.println("=== Book My Stay App ===");

        // Step 1: Setup room inventory
        RoomInventory inventory = new RoomInventory();
        inventory.addRoom("Deluxe", 3);
        inventory.addRoom("Suite", 0);
        inventory.addRoom("Standard", 5);

        // Step 2: Setup room details
        Map<String, Room> roomDetails = new HashMap<>();
        roomDetails.put("Deluxe", new Room("Deluxe", 3000));
        roomDetails.put("Suite", new Room("Suite", 7000));
        roomDetails.put("Standard", new Room("Standard", 2000));

        // Step 3: Search (READ-ONLY OPERATION)
        System.out.println("\nAvailable Rooms:\n");

        for (Map.Entry<String, Integer> entry : inventory.getAvailability().entrySet()) {
            String type = entry.getKey();
            int count = entry.getValue();

            // Filter unavailable rooms
            if (count > 0) {
                Room room = roomDetails.get(type);

                room.displayDetails();
                System.out.println("Available Units: " + count);
                System.out.println("------------------------");
            }
        }

        System.out.println("\n(Search completed without modifying inventory)");
    }
}
