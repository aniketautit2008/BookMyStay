import java.util.*;

// Service class
class Service {
    String name;
    double cost;

    public Service(String name, double cost) {
        this.name = name;
        this.cost = cost;
    }

    @Override
    public String toString() {
        return name + " (₹" + cost + ")";
    }
}

public class Main{

    public static void main(String[] args) {

        System.out.println("=== Book My Stay App ===");

        // Step 1: Assume reservation IDs already exist (from UC6)
        String res1 = "RES-101";
        String res2 = "RES-102";

        // Step 2: Map reservation → list of services
        Map<String, List<Service>> addOnMap = new HashMap<>();

        // Step 3: Create services
        Service breakfast = new Service("Breakfast", 500);
        Service spa = new Service("Spa", 1500);
        Service pickup = new Service("Airport Pickup", 800);

        // Step 4: Assign services to reservations
        addOnMap.putIfAbsent(res1, new ArrayList<>());
        addOnMap.get(res1).add(breakfast);
        addOnMap.get(res1).add(spa);

        addOnMap.putIfAbsent(res2, new ArrayList<>());
        addOnMap.get(res2).add(pickup);

        // Step 5: Display services and calculate cost
        System.out.println("\nAdd-On Services:\n");

        for (String resId : addOnMap.keySet()) {

            List<Service> services = addOnMap.get(resId);

            System.out.println("Reservation ID: " + resId);

            double totalCost = 0;

            for (Service s : services) {
                System.out.println(" - " + s);
                totalCost += s.cost;
            }

            System.out.println("Total Add-On Cost: ₹" + totalCost);
            System.out.println("---------------------------");
        }

        System.out.println("\n(Core booking remains unchanged)");
    }
}