/**
 * UseCase3InventorySetup
 *
 * Demonstrates centralized inventory management
 * using a HashMap in the Book My Stay application.
 *
 * @author Student
 * @version 3.1
 */

public class UseCase3InventorySetup {

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println(" Book My Stay - Hotel System v3.1 ");
        System.out.println("=================================\n");

        // Initialize inventory
        RoomInventory inventory = new RoomInventory();

        // Display initial inventory
        inventory.displayInventory();

        System.out.println("\nChecking availability of Double Room...");
        int available = inventory.getAvailability("Double Room");
        System.out.println("Available Double Rooms: " + available);

        // Update inventory example
        System.out.println("\nUpdating Double Room availability...");
        inventory.updateAvailability("Double Room", 2);

        System.out.println("\nUpdated Inventory:");
        inventory.displayInventory();

        System.out.println("\nInventory system execution completed.");
    }
}
