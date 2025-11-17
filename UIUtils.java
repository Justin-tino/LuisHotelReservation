import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

public class UIUtils {
    // Common colors for the UI
    public static final Color PRIMARY_COLOR = new Color(0, 128, 128); // Teal (signature color)
    public static final Color SECONDARY_COLOR = new Color(240, 248, 255); // Alice Blue
    public static final Color ACCENT_COLOR = new Color(255, 69, 0); // Red Orange for errors
    public static final Color TEXT_COLOR = Color.BLACK;
    public static final Color BACKGROUND_COLOR = Color.WHITE;

    // Common font
    public static final Font DEFAULT_FONT = new Font("Arial", Font.PLAIN, 14);
    public static final Font BOLD_FONT = new Font("Arial", Font.BOLD, 14);
    public static final Font TITLE_FONT = new Font("Arial", Font.BOLD, 18);

    // Method to style buttons
    public static void styleButton(JButton button) {
        button.setFont(DEFAULT_FONT);
        button.setBackground(PRIMARY_COLOR);
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
    }

    // Method to style labels
    public static void styleLabel(JLabel label) {
        label.setFont(DEFAULT_FONT);
        label.setForeground(TEXT_COLOR);
    }

    // Method to style text fields
    public static void styleTextField(JTextField textField) {
        textField.setFont(DEFAULT_FONT);
        textField.setBackground(SECONDARY_COLOR);
        textField.setBorder(BorderFactory.createLineBorder(PRIMARY_COLOR, 1));
    }

    // Method to style password fields
    public static void stylePasswordField(JPasswordField passwordField) {
        passwordField.setFont(DEFAULT_FONT);
        passwordField.setBackground(SECONDARY_COLOR);
        passwordField.setBorder(BorderFactory.createLineBorder(PRIMARY_COLOR, 1));
    }

    // Method to style combo boxes
    public static void styleComboBox(JComboBox<?> comboBox) {
        comboBox.setFont(DEFAULT_FONT);
        comboBox.setBackground(SECONDARY_COLOR);
        comboBox.setBorder(BorderFactory.createLineBorder(PRIMARY_COLOR, 1));
    }

    // Method to validate date string (YYYY-MM-DD)
    public static boolean isValidDate(String dateStr) {
        try {
            LocalDate.parse(dateStr, DateTimeFormatter.ISO_LOCAL_DATE);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    // Method to parse date safely
    public static LocalDate parseDate(String dateStr) {
        return LocalDate.parse(dateStr, DateTimeFormatter.ISO_LOCAL_DATE);
    }

    // Method to show error message
    public static void showError(Component parent, String message) {
        JOptionPane.showMessageDialog(parent, message, "Error", JOptionPane.ERROR_MESSAGE);
    }

    // Method to show success message
    public static void showSuccess(Component parent, String message) {
        JOptionPane.showMessageDialog(parent, message, "Success", JOptionPane.INFORMATION_MESSAGE);
    }
}
