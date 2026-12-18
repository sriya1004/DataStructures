package hotelrestaurant;

public class Hotel {
    private String name;
    private String location;
    private String phone;
    private double pricePerNight;

    public Hotel(String name, String location,
                 String phone, double pricePerNight) {
        this.name = name;
        this.location = location;
        this.phone = phone;
        this.pricePerNight = pricePerNight;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public String getPhone() {
        return phone;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    public String toString() {
        return "Hotel Name: " + name +
               "\nLocation: " + location +
               "\nPhone: " + phone +
               "\nPrice Per Night: Rs. " + pricePerNight;
    }
}