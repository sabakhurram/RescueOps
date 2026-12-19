
import java.util.ArrayList;
import java.io.File;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedWriter;
import java.io.BufferedReader;
import java.io.IOException;
import java.security.SecureRandom;
import java.security.spec.KeySpec;
import java.util.Base64;
import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;

public class AuthManager {

    private ArrayList<User> users = new ArrayList<>();

    private static final int ITERATIONS = 120000;
    private static final int KEY_LENGTH = 256;

    // Constructor
    public AuthManager() {
        loadUsers();
        initializeManagementAccount();
    }

    // =====================================
    // USER REGISTRATION
    // =====================================

    public boolean registerUser(String name, String email,
                                String password) {

        if (name == null || name.trim().isEmpty()
                || email == null || email.trim().isEmpty()
                || password == null || password.length() < 8) {

            System.out.println("Invalid registration details.");
            System.out.println("Password must contain at least 8 characters.");
            return false;
        }

        if (findUser(email) != null) {
            System.out.println("An account with this email already exists.");
            return false;
        }

        try {

            String passwordCredential = hashPassword(password);

            User newUser = new User(
                name, email, passwordCredential, "USER"
            );

            users.add(newUser);
            saveUsers();

            System.out.println("Registration successful!");
            return true;

        } catch (Exception e) {

            System.out.println("Registration error: " + e.getMessage());
            return false;
        }
    }

    // =====================================
    // LOGIN
    // =====================================

    public User login(String email, String password) {

        User selectedUser = findUser(email);

        if (selectedUser == null) {
            System.out.println("Account not found.");
            return null;
        }

        try {

            if (verifyPassword(password, selectedUser.getPassword())) {
                System.out.println("Login successful!");
                return selectedUser;
            }

        } catch (Exception e) {
            System.out.println("Login error: " + e.getMessage());
            return null;
        }

        System.out.println("Incorrect password.");
        return null;
    }

    // Find account using email
    private User findUser(String email) {

        for (int i = 0; i < users.size(); i++) {

            if (users.get(i).getEmail()
                    .equalsIgnoreCase(email)) {

                return users.get(i);
            }
        }

        return null;
    }

    // =====================================
    // PASSWORD HASHING
    // =====================================

    private String hashPassword(String password) throws Exception {

        byte[] salt = new byte[16];

        SecureRandom random = new SecureRandom();
        random.nextBytes(salt);

        KeySpec spec = new PBEKeySpec(
            password.toCharArray(),
            salt,
            ITERATIONS,
            KEY_LENGTH
        );

        SecretKeyFactory factory =
                SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");

        byte[] hash = factory.generateSecret(spec).getEncoded();

        String encodedSalt =
                Base64.getEncoder().encodeToString(salt);

        String encodedHash =
                Base64.getEncoder().encodeToString(hash);

        return encodedSalt + ":" + encodedHash;
    }

    // Verify entered password
    private boolean verifyPassword(String password,
                                   String storedCredential)
                                   throws Exception {

        String[] parts = storedCredential.split(":");

        if (parts.length != 2) {
            return false;
        }

        byte[] salt = Base64.getDecoder().decode(parts[0]);
        byte[] originalHash = Base64.getDecoder().decode(parts[1]);

        KeySpec spec = new PBEKeySpec(
            password.toCharArray(),
            salt,
            ITERATIONS,
            KEY_LENGTH
        );

        SecretKeyFactory factory =
                SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");

        byte[] enteredHash = factory.generateSecret(spec).getEncoded();

        if (enteredHash.length != originalHash.length) {
            return false;
        }

        int difference = 0;

        for (int i = 0; i < enteredHash.length; i++) {
            difference |= enteredHash[i] ^ originalHash[i];
        }

        return difference == 0;
    }

    // =====================================
    // DEFAULT MANAGEMENT ACCOUNT
    // =====================================

    private void initializeManagementAccount() {

        if (findUser("admin@rescueops.local") == null) {

            try {

                User admin = new User(
                    "RescueOps Administrator",
                    "admin@rescueops.local",
                    hashPassword("Admin@12345"),
                    "MANAGEMENT"
                );

                users.add(admin);
                saveUsers();

                System.out.println("Management account created.");

            } catch (Exception e) {
                System.out.println("Could not create management account.");
            }
        }
    }

    // =====================================
    // RESPONSE TEAM ACCOUNTS
    // =====================================

    public void createTeamAccount(ResponseTeam team) {

        String email = "team" + team.getTeamId()
                + "@rescueops.local";

        if (findUser(email) != null) {
            return;
        }

        try {

            String password = "Team" + team.getTeamId() + "@123";

            User teamUser = new User(
                team.getTeamName(),
                email,
                hashPassword(password),
                "RESPONSE_TEAM",
                team.getTeamId()
            );

            users.add(teamUser);
            saveUsers();

            System.out.println("Team account created for "
                    + team.getTeamName());

        } catch (Exception e) {
            System.out.println("Could not create team account.");
        }
    }

    // =====================================
    // FILE STORAGE
    // =====================================

    private void saveUsers() {

        File folder = new File("data");

        if (!folder.exists()) {
            folder.mkdirs();
        }

        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter("data/users.txt"))) {

            for (int i = 0; i < users.size(); i++) {

                User user = users.get(i);

                writer.write(
                    cleanField(user.getName()) + "|" +
                    cleanField(user.getEmail()) + "|" +
                    user.getPassword() + "|" +
                    user.getRole() + "|" +
                    user.getTeamId()
                );

                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error saving users: " + e.getMessage());
        }
    }

    private void loadUsers() {

        File file = new File("data/users.txt");

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(
                new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                try {

                    String[] data = line.split("\\|", -1);

                    if (data.length != 5) {
                        continue;
                    }

                    User user = new User(
                        data[0],
                        data[1],
                        data[2],
                        data[3],
                        Integer.parseInt(data[4])
                    );

                    users.add(user);

                } catch (Exception e) {
                    System.out.println("Invalid user record skipped.");
                }
            }

        } catch (IOException e) {
            System.out.println("Error loading users: " + e.getMessage());
        }
    }

    private String cleanField(String value) {

        return value.replace("|", "/")
                    .replace("\n", " ")
                    .replace("\r", " ");
    }
}
