import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class ReservationFrame extends JFrame {
    private String currentUser; // Current logged in user
    private ReservationManager manager; // Manager para sa reservations
    private JTabbedPane tabbedPane; // Tabbed pane for different sections
    private JTable roomsTable; // Table for available rooms
    private JTable bookingsTable; // Table for user bookings
    private JButton bookRoomButton; // Button to book room
    private JButton cancelBookingButton; // Button to cancel booking
    private JButton refreshRoomsButton; // Button to refresh rooms
    private JButton refreshBookingsButton; // Button to refresh bookings
    private JButton logoutButton; // Button para logout

    // Constructor para mag-setup ng reservation frame
    public ReservationFrame(String user) {
        this.currentUser = user;
        this.manager = new ReservationManager(); // Initialize manager

        setTitle("Hotel Administration System - Admin"); // Title for admin
        setSize(800, 600); // Size ng window
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Close on exit
        setLocationRelativeTo(null); // Center the window
        setLayout(new BorderLayout()); // Use BorderLayout
        getContentPane().setBackground(UIUtils.BACKGROUND_COLOR); // Set background color

        // Title panel
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(UIUtils.PRIMARY_COLOR);
        JLabel titleLabel = new JLabel("Hotel Administration System - Admin");
        titleLabel.setFont(UIUtils.TITLE_FONT);
        titleLabel.setForeground(Color.WHITE);
        titlePanel.add(titleLabel);
        add(titlePanel, BorderLayout.NORTH);

        // Tabbed pane
        tabbedPane = new JTabbedPane();
        tabbedPane.setFont(UIUtils.DEFAULT_FONT);

        // Rooms tab
        JPanel roomsPanel = new JPanel(new BorderLayout());
        roomsPanel.setBackground(UIUtils.BACKGROUND_COLOR);

        // Rooms table
        String[] roomColumns = { "ID", "Type", "Price" };
        DefaultTableModel roomsModel = new DefaultTableModel(roomColumns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make table read-only
            }
        };
        roomsTable = new JTable(roomsModel);
        roomsTable.setFont(UIUtils.DEFAULT_FONT);
        roomsTable.setRowHeight(25);
        JScrollPane roomsScrollPane = new JScrollPane(roomsTable);
        roomsPanel.add(roomsScrollPane, BorderLayout.CENTER);

        // Rooms buttons panel
        JPanel roomsButtonPanel = new JPanel(new FlowLayout());
        roomsButtonPanel.setBackground(UIUtils.BACKGROUND_COLOR);
        refreshRoomsButton = new JButton("Refresh Rooms");
        UIUtils.styleButton(refreshRoomsButton);
        bookRoomButton = new JButton("Book Selected Room");
        UIUtils.styleButton(bookRoomButton);
        roomsButtonPanel.add(refreshRoomsButton);
        roomsButtonPanel.add(bookRoomButton);
        roomsPanel.add(roomsButtonPanel, BorderLayout.SOUTH);

        tabbedPane.addTab("Available Rooms", roomsPanel);

        // Bookings tab
        JPanel bookingsPanel = new JPanel(new BorderLayout());
        bookingsPanel.setBackground(UIUtils.BACKGROUND_COLOR);

        // Bookings table
        String[] bookingColumns = { "ID", "User", "Room ID", "Type", "Check-in", "Check-out" };
        DefaultTableModel bookingsModel = new DefaultTableModel(bookingColumns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make table read-only
            }
        };
        bookingsTable = new JTable(bookingsModel);
        bookingsTable.setFont(UIUtils.DEFAULT_FONT);
        bookingsTable.setRowHeight(25);
        JScrollPane bookingsScrollPane = new JScrollPane(bookingsTable);
        bookingsPanel.add(bookingsScrollPane, BorderLayout.CENTER);

        // Bookings buttons panel
        JPanel bookingsButtonPanel = new JPanel(new FlowLayout());
        bookingsButtonPanel.setBackground(UIUtils.BACKGROUND_COLOR);
        refreshBookingsButton = new JButton("Refresh Bookings");
        UIUtils.styleButton(refreshBookingsButton);
        cancelBookingButton = new JButton("Cancel Selected Booking");
        UIUtils.styleButton(cancelBookingButton);
        bookingsButtonPanel.add(refreshBookingsButton);
        bookingsButtonPanel.add(cancelBookingButton);
        bookingsPanel.add(bookingsButtonPanel, BorderLayout.SOUTH);

        tabbedPane.addTab("All Bookings", bookingsPanel);

        add(tabbedPane, BorderLayout.CENTER);

        // Bottom panel for logout
        JPanel bottomPanel = new JPanel(new FlowLayout());
        bottomPanel.setBackground(UIUtils.BACKGROUND_COLOR);
        logoutButton = new JButton("Logout");
        UIUtils.styleButton(logoutButton);
        bottomPanel.add(logoutButton);
        add(bottomPanel, BorderLayout.SOUTH);

        // Load initial data
        loadRooms();
        loadBookings();

        // Add action listeners
        refreshRoomsButton.addActionListener(e -> loadRooms());
        bookRoomButton.addActionListener(e -> bookRoom());
        refreshBookingsButton.addActionListener(e -> loadBookings());
        cancelBookingButton.addActionListener(e -> cancelBooking());
        logoutButton.addActionListener(e -> logout());
    }

    // Helper method to generate date options for combo boxes
    private String[] generateDateOptions() {
        List<String> dates = new ArrayList<>();
        LocalDate start = LocalDate.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        for (int i = 0; i < 365; i++) {
            dates.add(start.plusDays(i).format(formatter));
        }
        return dates.toArray(new String[0]);
    }

    // Method to load available rooms into table
    private void loadRooms() {
        DefaultTableModel model = (DefaultTableModel) roomsTable.getModel();
        model.setRowCount(0); // Clear table
        List<Room> rooms = manager.getAvailableRooms();
        for (Room room : rooms) {
            model.addRow(new Object[] { room.getId(), room.getType(), "$" + room.getPrice() });
        }
    }

    // Method to load all bookings into table
    private void loadBookings() {
        DefaultTableModel model = (DefaultTableModel) bookingsTable.getModel();
        model.setRowCount(0); // Clear table
        List<Booking> bookings = manager.getAllBookings();
        for (Booking booking : bookings) {
            model.addRow(new Object[] { booking.getId(), booking.getUser(), booking.getRoom().getId(),
                    booking.getRoom().getType(),
                    booking.getCheckIn(), booking.getCheckOut() });
        }
    }

    // Method para book a room
    private void bookRoom() {
        int selectedRow = roomsTable.getSelectedRow();
        if (selectedRow == -1) {
            UIUtils.showError(this, "Please select a room to book.");
            return;
        }
        int roomId = (int) roomsTable.getValueAt(selectedRow, 0);

        // Create booking dialog
        JDialog bookingDialog = new JDialog(this, "Book Room for Person", true);
        bookingDialog.setSize(450, 300);
        bookingDialog.setLocationRelativeTo(this);
        bookingDialog.setLayout(new GridBagLayout());
        bookingDialog.getContentPane().setBackground(UIUtils.BACKGROUND_COLOR);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        // Person's name
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.EAST;
        JLabel personLabel = new JLabel("Person's Name:");
        UIUtils.styleLabel(personLabel);
        bookingDialog.add(personLabel, gbc);

        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        JTextField personField = new JTextField(15);
        UIUtils.styleTextField(personField);
        bookingDialog.add(personField, gbc);

        // Check-in
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.EAST;
        JLabel checkInLabel = new JLabel("Check-in Date:");
        UIUtils.styleLabel(checkInLabel);
        bookingDialog.add(checkInLabel, gbc);

        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        JComboBox<String> checkInCombo = new JComboBox<>(generateDateOptions());
        UIUtils.styleComboBox(checkInCombo);
        bookingDialog.add(checkInCombo, gbc);

        // Check-out
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.anchor = GridBagConstraints.EAST;
        JLabel checkOutLabel = new JLabel("Check-out Date:");
        UIUtils.styleLabel(checkOutLabel);
        bookingDialog.add(checkOutLabel, gbc);

        gbc.gridx = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        JComboBox<String> checkOutCombo = new JComboBox<>(generateDateOptions());
        UIUtils.styleComboBox(checkOutCombo);
        bookingDialog.add(checkOutCombo, gbc);

        // Buttons
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.setBackground(UIUtils.BACKGROUND_COLOR);
        JButton confirmButton = new JButton("Book for Person");
        UIUtils.styleButton(confirmButton);
        JButton cancelButton = new JButton("Cancel");
        UIUtils.styleButton(cancelButton);
        buttonPanel.add(confirmButton);
        buttonPanel.add(cancelButton);
        bookingDialog.add(buttonPanel, gbc);

        confirmButton.addActionListener(e -> {
            String personName = personField.getText().trim();
            String checkInStr = (String) checkInCombo.getSelectedItem();
            String checkOutStr = (String) checkOutCombo.getSelectedItem();

            if (personName.isEmpty()) {
                UIUtils.showError(bookingDialog, "Please enter the person's name.");
                return;
            }

            LocalDate checkIn = UIUtils.parseDate(checkInStr);
            LocalDate checkOut = UIUtils.parseDate(checkOutStr);

            if (!checkIn.isBefore(checkOut)) {
                UIUtils.showError(bookingDialog, "Check-out must be after check-in.");
                return;
            }

            if (manager.bookRoom(personName, roomId, checkIn, checkOut)) {
                UIUtils.showSuccess(bookingDialog, "Room booked successfully for " + personName + "!");
                bookingDialog.dispose();
                loadRooms(); // Refresh rooms
                loadBookings(); // Refresh bookings
            } else {
                UIUtils.showError(bookingDialog, "Failed to book room. Check availability or dates.");
            }
        });

        cancelButton.addActionListener(e -> bookingDialog.dispose());

        bookingDialog.setVisible(true);
    }

    // Method para cancel a booking
    private void cancelBooking() {
        int selectedRow = bookingsTable.getSelectedRow();
        if (selectedRow == -1) {
            UIUtils.showError(this, "Please select a booking to cancel.");
            return;
        }
        int bookingId = (int) bookingsTable.getValueAt(selectedRow, 0);

        int choice = JOptionPane.showConfirmDialog(this, "Are you sure you want to cancel this booking?",
                "Cancel Booking", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            if (manager.cancelBooking(bookingId)) {
                UIUtils.showSuccess(this, "Booking cancelled successfully!");
                loadRooms(); // Refresh rooms
                loadBookings(); // Refresh bookings
            } else {
                UIUtils.showError(this, "Failed to cancel booking.");
            }
        }
    }

    // Method para logout
    private void logout() {
        int choice = JOptionPane.showConfirmDialog(this, "Are you sure you want to logout?", "Logout",
                JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) {
            dispose(); // Close this frame
            new LoginFrame().setVisible(true); // Back to login
        }
    }
}
