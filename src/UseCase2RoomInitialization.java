public class UseCase2RoomInitialization {

    public static void main(String[] args) {

        System.out.println("=================================");
        System.out.println(" Book My Stay - Hotel System v2.1 ");
        System.out.println("=================================\n");

        // Create room objects
        Room single = new SingleRoom();
        Room doubleRoom = new DoubleRoom();
        Room suite = new SuiteRoom();

        // Static availability
        int singleAvailable = 5;
        int doubleAvailable = 3;
        int suiteAvailable = 2;

        // Display room details
        System.out.println("Single Room Details:");
        single.displayRoomDetails();
        System.out.println("Available Rooms: " + singleAvailable + "\n");

        System.out.println("Double Room Details:");
        doubleRoom.displayRoomDetails();
        System.out.println("Available Rooms: " + doubleAvailable + "\n");

        System.out.println("Suite Room Details:");
        suite.displayRoomDetails();
        System.out.println("Available Rooms: " + suiteAvailable + "\n");

        System.out.println("Application execution completed.");
    }
}
