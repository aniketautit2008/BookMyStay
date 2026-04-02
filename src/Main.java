import java.util.*;

// Reservation class
class Reservation {
    String guestName;
    String roomType;

    public Reservation(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }
}

// Main class
public class UseCase6RoomAllocationService {

    public static void main(String[] args) {

        System.out.println("=== Book My Stay App ===");

        // Step 1: Inventory
        Map<String, Integer> inventory = new HashMap<>();
        inventory.put("Deluxe", 2);
        inventory.put("Suite", 1);
        inventory.put("Standard", 2);

        // Step 2: Booking Queue (FIFO)
        Queue<Reservation> queue = new LinkedList<>();
        queue.add(new Reservation("Aniket", "Deluxe"));
        queue.add(new Reservation("Rahul", "Suite"));
        queue.add(new Reservation("Priya", "Deluxe"));
        queue.add(new Reservation("Neha", "Deluxe")); // may fail

        // Step 3: Track allocated room IDs
        Set<String> allocatedRoomIds = new HashSet<>();

        // Step 4: Map room type → assigned IDs
        Map<String, Set<String>> allocationMap = new HashMap<>();

        // Step 5: Process queue
        System.out.println("\nProcessing Bookings:\n");

        while (!queue.isEmpty()) {

            Reservation r = queue.poll();
            String type = r.roomType;

            // Check availability
            if (inventory.getOrDefault(type, 0) > 0) {

                // Generate unique room ID
                String roomId;
                do {
                    roomId = type.substring(0, 2).toUpperCase() + "-" + (int)(Math.random() * 1000);
                } while (allocatedRoomIds.contains(roomId));

                // Add to allocated set
                allocatedRoomIds.add(roomId);

                // Map room type to IDs
                allocationMap.putIfAbsent(type, new HashSet<>());
                allocationMap.get(type).add(roomId);

                // Update inventory
                inventory.put(type, inventory.get(type) - 1);

                // Confirm booking
                System.out.println("Booking CONFIRMED for " + r.guestName +
                        " | Room: " + type +
                        " | ID: " + roomId);

            } else {
                System.out.println("Booking FAILED for " + r.guestName +
                        " | Room: " + type + " not available");
            }
        }

        // Final allocation summary
        System.out.println("\nFinal Allocation Map:");
        for (String type : allocationMap.keySet()) {
            System.out.println(type + " -> " + allocationMap.get(type));
        }
    }
}