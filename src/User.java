
public class User {

    private String name;
    private String email;
    private String password;
    private String role;
    private int teamId;

    // Constructor for ordinary users and management
    public User(String name, String email,
                String password, String role) {

        this(name, email, password, role, 0);
    }

    // Constructor including response team ID
    public User(String name, String email,
                String password, String role, int teamId) {

        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }

        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("Email cannot be empty.");
        }

        if (password == null || password.trim().isEmpty()) {
            throw new IllegalArgumentException("Password cannot be empty.");
        }

        if (!role.equals("USER")
                && !role.equals("MANAGEMENT")
                && !role.equals("RESPONSE_TEAM")) {
            throw new IllegalArgumentException("Invalid user role.");
        }

        if (role.equals("RESPONSE_TEAM") && teamId <= 0) {
            throw new IllegalArgumentException("Valid team ID required.");
        }

        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
        this.teamId = teamId;
    }

    // Getters
    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public String getRole() {
        return role;
    }

    public int getTeamId() {
        return teamId;
    }

    public void displayUser() {

        System.out.println("Name: " + name);
        System.out.println("Email: " + email);
        System.out.println("Role: " + role);

        if (role.equals("RESPONSE_TEAM")) {
            System.out.println("Team ID: " + teamId);
        }
    }
}
