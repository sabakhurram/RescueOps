import java.util.ArrayList;

public class RescueOpsManager {

    ArrayList<Incident> incidents = new ArrayList<>();

    // Add an incident
    public void addIncident(Incident incident) {
        incidents.add(incident);
    }

    // Display all incidents
    public void displayAllIncidents() {

        for (int i = 0; i < incidents.size(); i++) {
            System.out.println("\nIncident " + (i + 1));
            incidents.get(i).displayIncident();
        }

        System.out.println("\nTotal incidents: " + incidents.size());
    }

    // Search for an incident using its ID
    public void searchIncident(int searchId) {

        boolean found = false;

        for (int i = 0; i < incidents.size(); i++) {

            if (incidents.get(i).incidentId == searchId) {
                System.out.println("\n--- Incident Found ---");
                incidents.get(i).displayIncident();

                found = true;
                break;
            }
        }

        if (found == false) {
            System.out.println("\nIncident not found.");
        }
    }

    // Update an incident's status
   
    // Update an incident's status
    public void updateIncidentStatus(int searchId, String newStatus) {

        // Validate the new status
        if (!newStatus.equals("Reported")
                && !newStatus.equals("In Progress")
                && !newStatus.equals("Resolved")) {

            System.out.println("Invalid status! Use Reported, In Progress, or Resolved.");
            return;
        }

        boolean found = false;

        for (int i = 0; i < incidents.size(); i++) {

            if (incidents.get(i).incidentId == searchId) {

                incidents.get(i).status = newStatus;

                System.out.println("Incident status updated successfully.");
                found = true;
                break;
            }
        }

        if (found == false) {
            System.out.println("Incident not found. Status not updated.");
        }
    }

   // Register a new incident without duplicate IDs
public void registerIncident(Incident incident) {

    // Check whether the ID already exists
    for (int i = 0; i < incidents.size(); i++) {

        if (incidents.get(i).incidentId == incident.incidentId) {

            System.out.println(
                "Error: This incident ID already exists!"
            );

            return;
        }
    }

    // Add the incident if its ID is unique
    incidents.add(incident);

    System.out.println("Incident registered successfully!");
}

}