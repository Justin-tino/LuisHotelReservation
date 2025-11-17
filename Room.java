public class Room {
    private int id; // Room ID
    private String type; // Type of room, e.g., Single, Double, Suite
    private double price; // Price per night
    private boolean available; // Availability status

    // Constructor para mag-initialize ng room
    public Room(int id, String type, double price, boolean available) {
        this.id = id;
        this.type = type;
        this.price = price;
        this.available = available;
    }

    // Getters and setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    // Override toString para magandang display
    @Override
    public String toString() {
        return "Room ID: " + id + ", Type: " + type + ", Price: $" + price + ", Available: "
                + (available ? "Yes" : "No");
    }
}
