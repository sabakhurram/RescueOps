
public class Incident {

    // Private attributes (Encapsulation)
    private int incidentId;
    private String incidentType;
    private String location;
    private String description;
    private String priority;
    private String status;

    // Parameterized constructor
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

    // Getters
    public int getIncidentId() {
        return incidentId;
    }

    public String getIncidentType() {
        return incidentType;
    }

    public String getLocation() {
        return location;
    }

    public String getDescription() {
        return description;
    }

    public String getPriority() {
        return priority;
    }

    public String getStatus() {
        return status;
    }

    // Setters
    public void setStatus(String status) {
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
