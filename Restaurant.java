package hotelrestaurant;

public class Restaurant {
    private String name;
    private String location;
    private String cuisine;
    private String phone;

    public Restaurant(String name, String location,
                      String cuisine, String phone) {
        this.name = name;
        this.location = location;
        this.cuisine = cuisine;
        this.phone = phone;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public String getCuisine() {
        return cuisine;
    }

    public String getPhone() {
        return phone;
    }

    public String toString() {
        return "Restaurant Name: " + name +
               "\nLocation: " + location +
               "\nCuisine: " + cuisine +
               "\nPhone: " + phone;
    }
}