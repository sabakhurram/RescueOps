
import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("======================================");
        System.out.println("             RESCUEOPS");
        System.out.println("     Emergency Response Simulator");
        System.out.println("======================================");

        RescueOpsManager manager = new RescueOpsManager();

        // LOAD PREVIOUSLY SAVED DATA
        manager.loadData();

        // CREATE MISSING DEFAULT TEAMS

        if (!manager.hasTeamType("Medical")) {

            MedicalTeam medicalTeam = new MedicalTeam(
                201,
                "Emergency Medical Team",
                "University Hospital",
                3,
                5
            );

            manager.registerTeam(medicalTeam);
        }

        if (!manager.hasTeamType("Firefighting")) {

            FirefighterTeam firefighterTeam = new FirefighterTeam(
                202,
                "Emergency Firefighting Team",
                "University Science Block",
                8,
                "Fire Extinguishers and Water Hoses"
            );

            manager.registerTeam(firefighterTeam);
        }

        if (!manager.hasTeamType("Traffic")) {

            TrafficTeam trafficTeam = new TrafficTeam(
                203,
                "Emergency Traffic Response Team",
                "University Main Gate",
                4,
                "Traffic Cones, First Aid Kit and Reflective Vests"
            );

            manager.registerTeam(trafficTeam);
        }

        // MAIN MENU
        int choice = 0;

        while (choice != 7) {

            System.out.println("\n========== RESCUEOPS MAIN MENU ==========");
            System.out.println("1. Display All Incidents");
            System.out.println("2. Register New Incident");
            System.out.println("3. Search Incident");
            System.out.println("4. Update Incident Status");
            System.out.println("5. Display All Response Teams");
            System.out.println("6. Assign Team to Incident");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");

            try {
                choice = input.nextInt();

            } catch (InputMismatchException e) {

                System.out.println("Invalid choice! Please enter a number.");
                input.nextLine();
                continue;
            }

            if (choice == 1) {
                manager.displayAllIncidents();
            }

            else if (choice == 2) {

                System.out.print("Enter incident ID: ");
                int id;

                try {
                    id = input.nextInt();
                } catch (InputMismatchException e) {
                    System.out.println("Invalid ID! Please enter a number.");
                    input.nextLine();
                    continue;
                }

                input.nextLine();

                System.out.print("Enter incident type (Medical/Fire/Traffic): ");
                String type = input.nextLine();

                System.out.print("Enter location: ");
                String location = input.nextLine();

                System.out.print("Enter description: ");
                String description = input.nextLine();

                System.out.print("Enter priority (High/Medium/Low): ");
                String priority = input.nextLine();

                if (!priority.equalsIgnoreCase("High")
                        && !priority.equalsIgnoreCase("Medium")
                        && !priority.equalsIgnoreCase("Low")) {

                    System.out.println("Invalid priority! Using Medium by default.");
                    priority = "Medium";
                }

                System.out.print("Enter status (Reported/In Progress/Resolved): ");
                String status = input.nextLine();

                if (!status.equalsIgnoreCase("Reported")
                        && !status.equalsIgnoreCase("In Progress")
                        && !status.equalsIgnoreCase("Resolved")) {

                    System.out.println("Invalid status! Using Reported by default.");
                    status = "Reported";
                }

                try {

                    Incident newIncident = new Incident(
                        id, type, location, description, priority, status
                    );

                    manager.registerIncident(newIncident);

                } catch (IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }

            else if (choice == 3) {

                System.out.print("Enter incident ID to search: ");
                int id;

                try {
                    id = input.nextInt();
                } catch (InputMismatchException e) {
                    System.out.println("Invalid ID! Please enter a number.");
                    input.nextLine();
                    continue;
                }

                manager.searchIncident(id);
            }

            else if (choice == 4) {

                System.out.print("Enter incident ID to update: ");
                int id;

                try {
                    id = input.nextInt();
                } catch (InputMismatchException e) {
                    System.out.println("Invalid ID! Please enter a number.");
                    input.nextLine();
                    continue;
                }

                input.nextLine();

                System.out.print("Enter new status: ");
                String status = input.nextLine();

                manager.updateIncidentStatus(id, status);
            }

            else if (choice == 5) {
                manager.displayAllTeams();
            }

            else if (choice == 6) {

                System.out.println("\n========== AVAILABLE INCIDENTS ==========");
                manager.displayAllIncidents();

                System.out.println("\n========== AVAILABLE RESPONSE TEAMS ==========");
                manager.displayAllTeams();

                System.out.print("\nEnter incident ID: ");
                int incidentId;

                try {
                    incidentId = input.nextInt();
                } catch (InputMismatchException e) {
                    System.out.println("Invalid incident ID!");
                    input.nextLine();
                    continue;
                }

                System.out.print("Enter response team ID: ");
                int teamId;

                try {
                    teamId = input.nextInt();
                } catch (InputMismatchException e) {
                    System.out.println("Invalid team ID!");
                    input.nextLine();
                    continue;
                }

                manager.assignTeamToIncident(incidentId, teamId);
            }

            else if (choice == 7) {
                System.out.println("Exiting RescueOps. Goodbye!");
            }

            else {
                System.out.println("Invalid choice. Please select 1-7.");
            }
        }

        input.close();
    }
}
