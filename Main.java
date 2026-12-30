import java.util.*;
class User {
    int userId;
    String name;
    String phone;
    User(int userId, String name, String phone) {
        this.userId = userId;
        this.name = name;
        this.phone = phone;
    }
}
class Ride {
    int rideId;
    int userId;
    String pickup;
    String drop;
    String rideType;
    double fare;
    String status;
    Ride(int rideId, int userId, String pickup,
         String drop, String rideType, double fare) {
        this.rideId = rideId;
        this.userId = userId;
        this.pickup = pickup;
        this.drop = drop;
        this.rideType = rideType;
        this.fare = fare;
        this.status = "Confirmed";
    }
    void displayRide() {
        System.out.println("----------------------------");
        System.out.println("Ride ID: " + rideId);
        System.out.println("User ID: " + userId);
        System.out.println("Pickup: " + pickup);
        System.out.println("Drop: " + drop);
        System.out.println("Ride Type: " + rideType);
        System.out.println("Fare: Rs. " + fare);
        System.out.println("Status: " + status);
    }
}
public class Main {
    static Scanner sc = new Scanner(System.in);
    // Java Collection Framework
    static HashMap<Integer, User> users = new HashMap<>();
    static ArrayList<Ride> rides = new ArrayList<>();
    static HashSet<Integer> rideIds = new HashSet<>();
    static int userId = 1;
    static int rideId = 101;
    // User Registration
    static void registerUser() {
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Phone Number: ");
        String phone = sc.nextLine();
        User user = new User(userId, name, phone);
        users.put(userId, user);
        System.out.println("Registration Successful!");
        System.out.println("Your User ID is: " + userId);
        userId++;
    }
    // Book a Ride
    static void bookRide() {
        if (users.isEmpty()) {
            System.out.println("Please register first!");
            return;
        }
        System.out.print("Enter User ID: ");
        int uid = Integer.parseInt(sc.nextLine());
        if (!users.containsKey(uid)) {
            System.out.println("User not found!");
            return;
        }
        System.out.print("Enter Pickup Location: ");
        String pickup = sc.nextLine();
        System.out.print("Enter Drop Location: ");
        String drop = sc.nextLine();
        System.out.println("Select Ride Type:");
        System.out.println("1. Bike");
        System.out.println("2. Auto");
        System.out.println("3. Car");
        int choice = Integer.parseInt(sc.nextLine());
        String type;
        double fare;
        switch (choice) {
            case 1:
                type = "Bike";
                fare = 50;
                break;
            case 2:
                type = "Auto";
                fare = 100;
                break;
            case 3:
                type = "Car";
                fare = 200;
                break;
            default:
                System.out.println("Invalid Ride Type!");
                return;
        }
        Ride ride = new Ride(
            rideId, uid, pickup, drop, type, fare
        );
        rides.add(ride);
        rideIds.add(rideId);
        System.out.println("Ride Booked Successfully!");
        System.out.println("Your Ride ID: " + rideId);
        System.out.println("Fare: Rs. " + fare);
        rideId++;
    }
    // View All Rides
    static void viewRides() {
        if (rides.isEmpty()) {
            System.out.println("No rides available!");
            return;
        }
        for (Ride r : rides) {
            r.displayRide();
        }
    }
    // Cancel Ride
    static void cancelRide() {
        System.out.print("Enter Ride ID: ");
        int id = Integer.parseInt(sc.nextLine());
        for (Ride r : rides) {
            if (r.rideId == id && r.status.equals("Confirmed")) {
                r.status = "Cancelled";
                System.out.println("Ride Cancelled Successfully!");
                return;
            }
        }
        System.out.println("Ride not found or already cancelled!");
    }
    // Main Method
    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n===== RIDE BOOKING SYSTEM =====");
            System.out.println("1. Register User");
            System.out.println("2. Book Ride");
            System.out.println("3. View Rides");
            System.out.println("4. Cancel Ride");
            System.out.println("5. Exit");
            System.out.print("Enter Your Choice: ");
            choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1:
                    registerUser();
                    break;
                case 2:
                    bookRide();
                    break;
                case 3:
                    viewRides();
                    break;
                case 4:
                    cancelRide();
                    break;
                case 5:
                    System.out.println("Thank You!");
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }
        } while (choice != 5);
        sc.close();
    }
}