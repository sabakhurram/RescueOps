
import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {

    private AuthManager authManager;
    private RescueOpsManager manager;

    private JTextField emailField;
    private JPasswordField passwordField;

    public LoginFrame(AuthManager authManager, RescueOpsManager manager) {

        this.authManager = authManager;
        this.manager = manager;

        setTitle("RescueOps - Login");
        setSize(450, 420);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new GridBagLayout());
        mainPanel.setBackground(new Color(245, 247, 250));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 25, 10, 25);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.gridx = 0;
        gbc.weightx = 1;

        JLabel title = new JLabel("RESCUEOPS", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(new Color(25, 45, 75));

        gbc.gridy = 0;
        mainPanel.add(title, gbc);

        JLabel subtitle = new JLabel(
            "Emergency Response Management System",
            SwingConstants.CENTER
        );

        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));

        gbc.gridy = 1;
        mainPanel.add(subtitle, gbc);

        JLabel emailLabel = new JLabel("Email Address");
        emailLabel.setFont(new Font("Arial", Font.BOLD, 14));

        gbc.gridy = 2;
        mainPanel.add(emailLabel, gbc);

        emailField = new JTextField();
        emailField.setFont(new Font("Arial", Font.PLAIN, 15));
        emailField.setPreferredSize(new Dimension(300, 35));

        gbc.gridy = 3;
        mainPanel.add(emailField, gbc);

        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setFont(new Font("Arial", Font.BOLD, 14));

        gbc.gridy = 4;
        mainPanel.add(passwordLabel, gbc);

        passwordField = new JPasswordField();
        passwordField.setFont(new Font("Arial", Font.PLAIN, 15));
        passwordField.setPreferredSize(new Dimension(300, 35));

        gbc.gridy = 5;
        mainPanel.add(passwordField, gbc);

        JButton loginButton = new JButton("Login");
        loginButton.setFont(new Font("Arial", Font.BOLD, 15));
        loginButton.setBackground(new Color(25, 65, 110));
        loginButton.setForeground(Color.WHITE);
        loginButton.setFocusPainted(false);

        gbc.gridy = 6;
        mainPanel.add(loginButton, gbc);

        JButton registerButton = new JButton("Create a User Account");
        registerButton.setFont(new Font("Arial", Font.PLAIN, 13));
        registerButton.setFocusPainted(false);

        gbc.gridy = 7;
        mainPanel.add(registerButton, gbc);

        loginButton.addActionListener(e -> login());
        registerButton.addActionListener(e -> register());

        add(mainPanel);
    }

    private void login() {

        String email = emailField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (email.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(
                this,
                "Please enter both email and password."
            );
            return;
        }

        User loggedInUser = authManager.login(email, password);

        if (loggedInUser == null) {
            JOptionPane.showMessageDialog(
                this,
                "Invalid email or password.",
                "Login Failed",
                JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        JOptionPane.showMessageDialog(
            this,
            "Welcome, " + loggedInUser.getName() + "!"
        );

        openDashboard(loggedInUser);
    }

    private void openDashboard(User user) {

        String role = user.getRole();

        if (role.equalsIgnoreCase("USER")) {

            new UserDashboardFrame(
                user, authManager, manager
            ).setVisible(true);

        } else if (role.equalsIgnoreCase("MANAGEMENT")) {

            new ManagementDashboardFrame(
                user, authManager, manager
            ).setVisible(true);

        } else if (role.equalsIgnoreCase("RESPONSE_TEAM")) {

            new TeamDashboardFrame(
                user, authManager, manager
            ).setVisible(true);
        }

        dispose();
    }

    private void register() {

        JTextField nameField = new JTextField();
        JTextField emailInput = new JTextField();
        JPasswordField passwordInput = new JPasswordField();

        Object[] fields = {
            "Full Name:", nameField,
            "Email Address:", emailInput,
            "Password (minimum 8 characters):", passwordInput
        };

        int result = JOptionPane.showConfirmDialog(
            this,
            fields,
            "Create User Account",
            JOptionPane.OK_CANCEL_OPTION
        );

        if (result != JOptionPane.OK_OPTION) {
            return;
        }

        String name = nameField.getText().trim();
        String email = emailInput.getText().trim();
        String password = new String(passwordInput.getPassword());

        boolean registered = authManager.registerUser(
            name, email, password
        );

        if (registered) {
            JOptionPane.showMessageDialog(
                this,
                "Account created successfully! You can now log in."
            );
        } else {
            JOptionPane.showMessageDialog(
                this,
                "Registration failed. Check your details or use another email.",
                "Registration Failed",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
