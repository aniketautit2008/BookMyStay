import java.util.*;

// Reservation
class Reservation {
    String guestName;
    String roomType;

    public Reservation(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }
}

// Shared Booking Processor
class BookingProcessor {

    private Queue<Reservation> requestQueue = new LinkedList<>();
    private Map<String, Integer> inventory = new HashMap<>();

    public BookingProcessor() {
        inventory.put("Deluxe", 2); // limited rooms
    }

    // Add requests (not critical section)
    public void addRequest(Reservation r) {
        requestQueue.offer(r);
    }

    // Critical Section
    public synchronized void processBooking() {

        if (requestQueue.isEmpty()) return;

        Reservation r = requestQueue.poll();

        int available = inventory.getOrDefault(r.roomType, 0);

        if (available > 0) {
            // simulate delay (race condition exposure)
            try { Thread.sleep(100); } catch (InterruptedException e) {}

            inventory.put(r.roomType, available - 1);

            System.out.println(Thread.currentThread().getName() +
                    " → Booking confirmed for " + r.guestName);
        } else {
            System.out.println(Thread.currentThread().getName() +
                    " → Booking failed for " + r.guestName + " (No rooms)");
        }
    }

    public void displayInventory() {
        System.out.println("\nFinal Inventory: " + inventory);
    }
}

// Worker Thread
class BookingThread extends Thread {

    private BookingProcessor processor;

    public BookingThread(BookingProcessor processor, String name) {
        super(name);
        this.processor = processor;
    }

    @Override
    public void run() {
        processor.processBooking();
    }
}

// Main Class
public class Main {

    public static void main(String[] args) {

        System.out.println("=== Concurrent Booking Simulation ===");

        BookingProcessor processor = new BookingProcessor();

        // Add multiple requests (more than available rooms)
        processor.addRequest(new Reservation("Aniket", "Deluxe"));
        processor.addRequest(new Reservation("Rahul", "Deluxe"));
        processor.addRequest(new Reservation("Priya", "Deluxe"));
        processor.addRequest(new Reservation("Neha", "Deluxe"));

        // Create threads (simulate multiple users)
        Thread t1 = new BookingThread(processor, "Thread-1");
        Thread t2 = new BookingThread(processor, "Thread-2");
        Thread t3 = new BookingThread(processor, "Thread-3");
        Thread t4 = new BookingThread(processor, "Thread-4");

        // Start threads
        t1.start();
        t2.start();
        t3.start();
        t4.start();

        // Wait for all threads to finish
        try {
            t1.join();
            t2.join();
            t3.join();
            t4.join();
        } catch (InterruptedException e) {}

        processor.displayInventory();

        System.out.println("\n(System remained consistent under concurrency)");
    }
}