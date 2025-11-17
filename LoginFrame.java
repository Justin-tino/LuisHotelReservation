import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class LoginFrame extends JFrame {
    private JTextField usernameField; // Field para username
    private JPasswordField passwordField; // Field para password
    private JButton loginButton; // Button para login

    // Constructor para mag-setup ng login frame
    public LoginFrame() {
        setTitle("Hotel Reservation System - Login"); // Title ng window
        setSize(450, 250); // Size ng window
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Close on exit
        setLocationRelativeTo(null); // Center the window
        setLayout(new BorderLayout()); // Use BorderLayout for better structure
        getContentPane().setBackground(UIUtils.BACKGROUND_COLOR); // Set background color

        // Title panel
        JPanel titlePanel = new JPanel();
        titlePanel.setBackground(UIUtils.PRIMARY_COLOR);
        JLabel titleLabel = new JLabel("Welcome to Hotel Reservation System");
        titleLabel.setFont(UIUtils.TITLE_FONT);
        titleLabel.setForeground(Color.WHITE);
        titlePanel.add(titleLabel);
        add(titlePanel, BorderLayout.NORTH);

        // Form panel
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(UIUtils.BACKGROUND_COLOR);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);

        // Username label and field
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.anchor = GridBagConstraints.EAST;
        JLabel usernameLabel = new JLabel("Username:");
        UIUtils.styleLabel(usernameLabel);
        formPanel.add(usernameLabel, gbc);

        gbc.gridx = 1;
        gbc.gridy = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        usernameField = new JTextField(15);
        UIUtils.styleTextField(usernameField);
        formPanel.add(usernameField, gbc);

        // Password label and field
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.anchor = GridBagConstraints.EAST;
        JLabel passwordLabel = new JLabel("Password:");
        UIUtils.styleLabel(passwordLabel);
        formPanel.add(passwordLabel, gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        passwordField = new JPasswordField(15);
        UIUtils.stylePasswordField(passwordField);
        formPanel.add(passwordField, gbc);

        // Login button
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        loginButton = new JButton("Login");
        UIUtils.styleButton(loginButton);
        formPanel.add(loginButton, gbc);

        add(formPanel, BorderLayout.CENTER);

        // Add action listener para login button
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String username = usernameField.getText().trim(); // Get username
                String password = new String(passwordField.getPassword()); // Get password

                // Check if credentials are correct (default: luis/luis)
                if ("luis".equals(username) && "luis".equals(password)) {
                    UIUtils.showSuccess(LoginFrame.this, "Login successful!");
                    dispose(); // Close login frame
                    new ReservationFrame(username).setVisible(true); // Open main frame
                } else {
                    UIUtils.showError(LoginFrame.this, "Invalid username or password.");
                }
            }
        });
    }
}
