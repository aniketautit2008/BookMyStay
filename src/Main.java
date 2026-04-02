import java.util.*;

// Reservation class
class Reservation {
    String guestName;
    String roomType;

    public Reservation(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }

    @Override
    public String toString() {
        return guestName + " requested " + roomType;
    }
}

public class Main {

    public static void main(String[] args) {

        System.out.println("=== Book My Stay App ===");

        // Queue to store booking requests
        Queue<Reservation> bookingQueue = new LinkedList<>();

        // Step 1: Add booking requests
        bookingQueue.add(new Reservation("Aniket", "Deluxe"));
        bookingQueue.add(new Reservation("Rahul", "Suite"));
        bookingQueue.add(new Reservation("Priya", "Standard"));

        System.out.println("\nBooking Requests Added to Queue:\n");

        // Display queue
        for (Reservation r : bookingQueue) {
            System.out.println(r);
        }

        // Step 2: Process queue (FIFO demonstration)
        System.out.println("\nProcessing Requests (FIFO Order):\n");

        while (!bookingQueue.isEmpty()) {
            Reservation current = bookingQueue.poll(); // removes head
            System.out.println("Processing: " + current);
        }

        System.out.println("\nAll requests processed fairly.");
    }
}
