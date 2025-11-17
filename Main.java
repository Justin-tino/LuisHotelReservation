import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        // Launch the login frame on the Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            new LoginFrame().setVisible(true);
        });
    }
}
