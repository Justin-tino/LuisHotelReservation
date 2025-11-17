import java.time.LocalDate;

public class Booking {
    private int id; // Booking ID
    private String user; // Username ng nag-book
    private Room room; // Room na binook
    private LocalDate checkIn; // Check-in date
    private LocalDate checkOut; // Check-out date

    // Constructor para mag-initialize ng booking
    public Booking(int id, String user, Room room, LocalDate checkIn, LocalDate checkOut) {
        this.id = id;
        this.user = user;
        this.room = room;
        this.checkIn = checkIn;
        this.checkOut = checkOut;
    }

    // Getters and setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUser() {
        return user;
    }

    public void setUser(String user) {
        this.user = user;
    }

    public Room getRoom() {
        return room;
    }

    public void setRoom(Room room) {
        this.room = room;
    }

    public LocalDate getCheckIn() {
        return checkIn;
    }

    public void setCheckIn(LocalDate checkIn) {
        this.checkIn = checkIn;
    }

    public LocalDate getCheckOut() {
        return checkOut;
    }

    public void setCheckOut(LocalDate checkOut) {
        this.checkOut = checkOut;
    }

    // Override toString para magandang display
    @Override
    public String toString() {
        return "Booking ID: " + id + ", User: " + user + ", Room: " + room.getId() + " (" + room.getType()
                + "), Check-in: " + checkIn + ", Check-out: " + checkOut;
    }
}
