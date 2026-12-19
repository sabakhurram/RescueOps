
import javax.swing.SwingUtilities;

public class Main {

    public static void main(String[] args) {

        System.out.println("======================================");
        System.out.println("             RESCUEOPS");
        System.out.println("     Emergency Response System");
        System.out.println("======================================");

        // Initialize incident and team management
        RescueOpsManager manager = new RescueOpsManager();

        // Load saved teams and incidents
        manager.loadData();

        // Create missing default teams
        if (!manager.hasTeamType("Medical")) {

            manager.registerTeam(new MedicalTeam(
                201,
                "Emergency Medical Team",
                "University Hospital",
                3,
                5
            ));
        }

        if (!manager.hasTeamType("Firefighting")) {

            manager.registerTeam(new FirefighterTeam(
                202,
                "Emergency Firefighting Team",
                "University Science Block",
                8,
                "Fire Extinguishers and Water Hoses"
            ));
        }

        if (!manager.hasTeamType("Traffic")) {

            manager.registerTeam(new TrafficTeam(
                203,
                "Emergency Traffic Response Team",
                "University Main Gate",
                4,
                "Traffic Cones, First Aid Kit and Reflective Vests"
            ));
        }

        // Initialize authentication
        AuthManager authManager = new AuthManager();

        // Create accounts for all response teams
        for (int i = 0; i < manager.getAllTeams().size(); i++) {

            authManager.createTeamAccount(
                manager.getAllTeams().get(i)
            );
        }

        System.out.println("\nRescueOps initialized successfully!");

        // Open the graphical application
        SwingUtilities.invokeLater(() -> {
            new LoginFrame(authManager, manager).setVisible(true);
        });
    }
}
