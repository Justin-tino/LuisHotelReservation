import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ReservationManager {
    private List<Room> rooms; // Listahan ng rooms
    private List<Booking> bookings; // Listahan ng bookings
    private int nextBookingId = 1; // Para sa unique booking ID

    // Constructor para mag-initialize ng manager
    public ReservationManager() {
        rooms = new ArrayList<>();
        bookings = new ArrayList<>();
        initializeRooms(); // Mag-add ng sample rooms
    }

    // Initialize sample rooms
    private void initializeRooms() {
        rooms.add(new Room(1, "Single", 100.0, true));
        rooms.add(new Room(2, "Double", 150.0, true));
        rooms.add(new Room(3, "Suite", 250.0, true));
        rooms.add(new Room(4, "Single", 100.0, true));
        rooms.add(new Room(5, "Double", 150.0, true));
    }

    // Get available rooms
    public List<Room> getAvailableRooms() {
        List<Room> available = new ArrayList<>();
        for (Room room : rooms) {
            if (room.isAvailable()) {
                available.add(room);
            }
        }
        return available;
    }

    // Book a room
    public boolean bookRoom(String user, int roomId, LocalDate checkIn, LocalDate checkOut) {
        Room room = findRoomById(roomId);
        if (room != null && room.isAvailable() && checkIn.isBefore(checkOut)) {
            room.setAvailable(false); // Mark as booked
            Booking booking = new Booking(nextBookingId++, user, room, checkIn, checkOut);
            bookings.add(booking);
            return true;
        }
        return false;
    }

    // Get bookings for a user
    public List<Booking> getBookingsForUser(String user) {
        List<Booking> userBookings = new ArrayList<>();
        for (Booking booking : bookings) {
            if (booking.getUser().equals(user)) {
                userBookings.add(booking);
            }
        }
        return userBookings;
    }

    // Get all bookings
    public List<Booking> getAllBookings() {
        return new ArrayList<>(bookings);
    }

    // Cancel a booking
    public boolean cancelBooking(int bookingId) {
        for (Booking booking : bookings) {
            if (booking.getId() == bookingId) {
                booking.getRoom().setAvailable(true); // Mark room as available
                bookings.remove(booking);
                return true;
            }
        }
        return false;
    }

    // Helper method to find room by ID
    private Room findRoomById(int id) {
        for (Room room : rooms) {
            if (room.getId() == id) {
                return room;
            }
        }
        return null;
    }
}
