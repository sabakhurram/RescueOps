
import java.util.ArrayList;

public class RescueOpsManager {

    private ArrayList<Incident> incidents = new ArrayList<>();

    // Register a new incident without duplicate IDs
    public void registerIncident(Incident incident) {

        for (int i = 0; i < incidents.size(); i++) {

            if (incidents.get(i).getIncidentId()
                    == incident.getIncidentId()) {

                System.out.println("Error: This incident ID already exists!");
                return;
            }
        }

        incidents.add(incident);
        System.out.println("Incident registered successfully!");
    }

    // Display all incidents
    public void displayAllIncidents() {

        if (incidents.isEmpty()) {
            System.out.println("No incidents available.");
            return;
        }

        for (int i = 0; i < incidents.size(); i++) {

            System.out.println("\nIncident " + (i + 1));
            incidents.get(i).displayIncident();
        }

        System.out.println("\nTotal incidents: " + incidents.size());
    }

    // Search incident using ID
    public void searchIncident(int searchId) {

        boolean found = false;

        for (int i = 0; i < incidents.size(); i++) {

            if (incidents.get(i).getIncidentId() == searchId) {

                System.out.println("\n--- Incident Found ---");
                incidents.get(i).displayIncident();

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("\nIncident not found.");
        }
    }

    // Update incident status
    public void updateIncidentStatus(int searchId, String newStatus) {

       if (!newStatus.equalsIgnoreCase("Reported")
        && !newStatus.equalsIgnoreCase("In Progress")
        && !newStatus.equalsIgnoreCase("Resolved")) {

            System.out.println("Invalid status! Use Reported, In Progress, or Resolved.");
            return;
        }

        boolean found = false;

        for (int i = 0; i < incidents.size(); i++) {

            if (incidents.get(i).getIncidentId() == searchId) {

                incidents.get(i).setStatus(newStatus);

                System.out.println("Incident status updated successfully.");
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Incident not found. Status not updated.");
        }
    }
}
