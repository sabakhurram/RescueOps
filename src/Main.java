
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

        // Sample incidents
        Incident incident1 = new Incident(
            101, "Medical", "University Block B",
            "Simulated medical emergency", "High", "Reported"
        );

        Incident incident2 = new Incident(
            102, "Fire", "University Cafeteria",
            "Simulated fire alarm", "High", "Reported"
        );

        Incident incident3 = new Incident(
            103, "Traffic", "University Main Gate",
            "Simulated traffic accident", "Medium", "Reported"
        );

        manager.registerIncident(incident1);
        manager.registerIncident(incident2);
        manager.registerIncident(incident3);

        int choice = 0;

        while (choice != 5) {

            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. Display All Incidents");
            System.out.println("2. Register New Incident");
            System.out.println("3. Search Incident");
            System.out.println("4. Update Incident Status");
            System.out.println("5. Exit");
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

            } else if (choice == 2) {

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

                System.out.print("Enter incident type: ");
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

                Incident newIncident = new Incident(
                    id, type, location, description, priority, status
                );

                manager.registerIncident(newIncident);

            } else if (choice == 3) {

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

            } else if (choice == 4) {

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

            } else if (choice == 5) {

                System.out.println("Exiting RescueOps. Goodbye!");

            } else {

                System.out.println("Invalid choice. Please select 1-5.");
            }
        }

        input.close();
    }
}
