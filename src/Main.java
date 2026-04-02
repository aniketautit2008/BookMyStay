import java.io.*;
import java.util.*;

// Reservation class
class Reservation implements Serializable {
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

// System State Wrapper
class SystemState implements Serializable {
    Map<String, Integer> inventory;
    List<Reservation> bookings;

    public SystemState(Map<String, Integer> inventory, List<Reservation> bookings) {
        this.inventory = inventory;
        this.bookings = bookings;
    }
}

// Persistence Service
class PersistenceService {

    private static final String FILE_NAME = "system_state.dat";

    // Save state
    public void save(SystemState state) {
        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {

            oos.writeObject(state);
            System.out.println("State saved successfully.");

        } catch (IOException e) {
            System.out.println("Error saving state: " + e.getMessage());
        }
    }

    // Load state
    public SystemState load() {
        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream(FILE_NAME))) {

            System.out.println("State loaded successfully.");
            return (SystemState) ois.readObject();

        } catch (FileNotFoundException e) {
            System.out.println("No previous state found. Starting fresh.");
        } catch (Exception e) {
            System.out.println("Error loading state: " + e.getMessage());
        }

        // fallback safe state
        return new SystemState(new HashMap<>(), new ArrayList<>());
    }
}

// Main Class
public class Main {

    public static void main(String[] args) {

        System.out.println("=== Book My Stay App ===");

        PersistenceService service = new PersistenceService();

        // STEP 1: Load previous state
        SystemState state = service.load();

        // If fresh start, initialize
        if (state.inventory.isEmpty()) {
            state.inventory.put("Deluxe", 2);
            state.inventory.put("Suite", 1);
        }

        // STEP 2: Simulate bookings
        state.bookings.add(new Reservation("Aniket", "Deluxe", "DE-101"));
        state.bookings.add(new Reservation("Rahul", "Suite", "SU-201"));

        // Update inventory
        state.inventory.put("Deluxe", state.inventory.get("Deluxe") - 1);
        state.inventory.put("Suite", state.inventory.get("Suite") - 1);

        // STEP 3: Display current state
        System.out.println("\nCurrent Bookings:");
        for (Reservation r : state.bookings) {
            System.out.println(r);
        }

        System.out.println("\nInventory:");
        for (String type : state.inventory.keySet()) {
            System.out.println(type + " → " + state.inventory.get(type));
        }

        // STEP 4: Save state before exit
        service.save(state);

        System.out.println("\n(System state persisted successfully)");
    }
}