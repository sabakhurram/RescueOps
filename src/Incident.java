public class Incident {

    // Incident information
    int incidentId;
    String incidentType;
    String location;
    String description;
    String priority;
    String status;

    // Constructor
    public Incident(int incidentId, String incidentType,
                    String location, String description,
                    String priority, String status) {

        this.incidentId = incidentId;
        this.incidentType = incidentType;
        this.location = location;
        this.description = description;
        this.priority = priority;
        this.status = status;
    }

    // Display incident information
    public void displayIncident() {

        System.out.println("Incident ID: " + incidentId);
        System.out.println("Type: " + incidentType);
        System.out.println("Location: " + location);
        System.out.println("Description: " + description);
        System.out.println("Priority: " + priority);
        System.out.println("Status: " + status);
    }
}