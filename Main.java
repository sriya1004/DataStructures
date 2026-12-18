package hotelrestaurant;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ManagementSystem system = new ManagementSystem();

        int choice = -1;

        do {

            System.out.println("\n======================================");
            System.out.println(" HOTEL AND RESTAURANT LOCATION SYSTEM");
            System.out.println("======================================");

            System.out.println("1. Add Hotel");
            System.out.println("2. Add Restaurant");
            System.out.println("3. View All Hotels");
            System.out.println("4. View All Restaurants");
            System.out.println("5. Search Hotel");
            System.out.println("6. Search Restaurant");
            System.out.println("7. Delete Hotel");
            System.out.println("8. Delete Restaurant");
            System.out.println("9. Add Location Connection");
            System.out.println("10. View Location Connections");
            System.out.println("11. Find Shortest Route");
            System.out.println("0. Exit");

            System.out.print("\nEnter your choice: ");

            try {
                choice = Integer.parseInt(sc.nextLine());

                switch (choice) {

                    case 1:
                        system.addHotel(sc);
                        break;

                    case 2:
                        system.addRestaurant(sc);
                        break;

                    case 3:
                        system.viewHotels();
                        break;

                    case 4:
                        system.viewRestaurants();
                        break;

                    case 5:
                        system.searchHotel(sc);
                        break;

                    case 6:
                        system.searchRestaurant(sc);
                        break;

                    case 7:
                        system.deleteHotel(sc);
                        break;

                    case 8:
                        system.deleteRestaurant(sc);
                        break;

                    case 9:
                        system.addLocationConnection(sc);
                        break;

                    case 10:
                        system.viewLocationConnections();
                        break;

                    case 11:
                        system.findRoute(sc);
                        break;

                    case 0:
                        System.out.println(
                            "Thank you for using our system!");
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            }

        } while (choice != 0);

        sc.close();
    }
}