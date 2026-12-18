package hotelrestaurant;

import java.util.*;

public class ManagementSystem {

    private ArrayList<Hotel> hotels = new ArrayList<>();
    private ArrayList<Restaurant> restaurants = new ArrayList<>();

    private HashMap<String, Hotel> hotelMap = new HashMap<>();
    private HashMap<String, Restaurant> restaurantMap = new HashMap<>();

    private LocationGraph locationGraph = new LocationGraph();

    private String key(String name) {
        return name.trim().toLowerCase();
    }

    public ManagementSystem() {
        addSampleData();
    }

    private void addSampleData() {

        addHotelRecord(new Hotel("Sunrise Hotel",
            "Central Park", "9876543210", 2200));

        addHotelRecord(new Hotel("Green Leaf Inn",
            "Lake Road", "9876501234", 1800));

        addRestaurantRecord(new Restaurant("Spice Garden",
            "Central Park", "Indian", "9123456780"));

        addRestaurantRecord(new Restaurant("Cafe Corner",
            "Market Square", "Cafe", "9123456781"));

        locationGraph.addConnection("Central Park", "Lake Road", 3);
        locationGraph.addConnection("Lake Road", "Market Square", 2);
        locationGraph.addConnection("Central Park", "Market Square", 7);
        locationGraph.addConnection("Market Square", "Bus Stand", 1.5);
    }

    private void addHotelRecord(Hotel h) {
        hotels.add(h);
        hotelMap.put(key(h.getName()), h);
        locationGraph.addLocation(h.getLocation());
    }

    private void addRestaurantRecord(Restaurant r) {
        restaurants.add(r);
        restaurantMap.put(key(r.getName()), r);
        locationGraph.addLocation(r.getLocation());
    }

    public void addHotel(Scanner sc) {

        System.out.print("Enter hotel name: ");
        String name = sc.nextLine();

        System.out.print("Enter location: ");
        String location = sc.nextLine();

        System.out.print("Enter phone: ");
        String phone = sc.nextLine();

        System.out.print("Enter price per night: ");
        double price = Double.parseDouble(sc.nextLine());

        if (hotelMap.containsKey(key(name)) ||
            restaurantMap.containsKey(key(name))) {
            System.out.println("Name already exists!");
            return;
        }

        Hotel h = new Hotel(name, location, phone, price);

        addHotelRecord(h);

        System.out.println("Hotel added successfully!");
    }

    public void addRestaurant(Scanner sc) {

        System.out.print("Enter restaurant name: ");
        String name = sc.nextLine();

        System.out.print("Enter location: ");
        String location = sc.nextLine();

        System.out.print("Enter cuisine: ");
        String cuisine = sc.nextLine();

        System.out.print("Enter phone: ");
        String phone = sc.nextLine();

        if (hotelMap.containsKey(key(name)) ||
            restaurantMap.containsKey(key(name))) {
            System.out.println("Name already exists!");
            return;
        }

        Restaurant r = new Restaurant(
            name, location, cuisine, phone);

        addRestaurantRecord(r);

        System.out.println("Restaurant added successfully!");
    }

    public void viewHotels() {

        System.out.println("\n--- HOTEL LIST ---");

        if (hotels.isEmpty()) {
            System.out.println("No hotels available.");
            return;
        }

        for (Hotel h : hotels) {
            System.out.println("\n" + h);
        }
    }

    public void viewRestaurants() {

        System.out.println("\n--- RESTAURANT LIST ---");

        if (restaurants.isEmpty()) {
            System.out.println("No restaurants available.");
            return;
        }

        for (Restaurant r : restaurants) {
            System.out.println("\n" + r);
        }
    }

    public void searchHotel(Scanner sc) {

        System.out.print("Enter hotel name: ");
        String name = sc.nextLine();

        Hotel h = hotelMap.get(key(name));

        if (h == null) {
            System.out.println("Hotel not found!");
        } else {
            System.out.println(h);
        }
    }

    public void searchRestaurant(Scanner sc) {

        System.out.print("Enter restaurant name: ");
        String name = sc.nextLine();

        Restaurant r = restaurantMap.get(key(name));

        if (r == null) {
            System.out.println("Restaurant not found!");
        } else {
            System.out.println(r);
        }
    }

    public void deleteHotel(Scanner sc) {

        System.out.print("Enter hotel name to delete: ");
        String name = sc.nextLine();

        Hotel h = hotelMap.remove(key(name));

        if (h == null) {
            System.out.println("Hotel not found!");
        } else {
            hotels.remove(h);
            System.out.println("Hotel deleted successfully!");
        }
    }

    public void deleteRestaurant(Scanner sc) {

        System.out.print("Enter restaurant name to delete: ");
        String name = sc.nextLine();

        Restaurant r = restaurantMap.remove(key(name));

        if (r == null) {
            System.out.println("Restaurant not found!");
        } else {
            restaurants.remove(r);
            System.out.println("Restaurant deleted successfully!");
        }
    }

    public void addLocationConnection(Scanner sc) {

        System.out.print("Enter starting location: ");
        String start = sc.nextLine();

        System.out.print("Enter destination location: ");
        String end = sc.nextLine();

        System.out.print("Enter distance in km: ");
        double distance = Double.parseDouble(sc.nextLine());

        locationGraph.addConnection(start, end, distance);
    }

    public void viewLocationConnections() {
        locationGraph.displayLocations();
    }

    public void findRoute(Scanner sc) {

        System.out.print("Enter starting location: ");
        String start = sc.nextLine();

        System.out.print("Enter destination location: ");
        String end = sc.nextLine();

        locationGraph.shortestPath(start, end);
    }
}