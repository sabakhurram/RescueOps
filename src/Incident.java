
public class Incident {

    // Private attributes (Encapsulation)
    private int incidentId;
    private String incidentType;
    private String location;
    private String description;
    private String priority;
    private String status;

    // Person who reported the incident
    private String reportedBy;

    // Reference to the assigned response team
    private ResponseTeam assignedTeam;

    // Original constructor (for existing console functionality)
    public Incident(int incidentId, String incidentType,
                    String location, String description,
                    String priority, String status) {

        this(incidentId, incidentType, location,
             description, priority, status, "Guest");
    }

    // Constructor with reporter information
    public Incident(int incidentId, String incidentType,
                    String location, String description,
                    String priority, String status,
                    String reportedBy) {

        if (incidentId <= 0) {
            throw new IllegalArgumentException(
                "Incident ID must be positive."
            );
        }

        if (incidentType == null || incidentType.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Incident type cannot be empty."
            );
        }

        if (location == null || location.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Location cannot be empty."
            );
        }

        if (description == null || description.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Description cannot be empty."
            );
        }

        if (reportedBy == null || reportedBy.trim().isEmpty()) {
            throw new IllegalArgumentException(
                "Reporter information cannot be empty."
            );
        }

        this.incidentId = incidentId;
        this.incidentType = incidentType;
        this.location = location;
        this.description = description;
        this.priority = priority;
        this.status = status;
        this.reportedBy = reportedBy;

        this.assignedTeam = null;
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

    public String getReportedBy() {
        return reportedBy;
    }

    public ResponseTeam getAssignedTeam() {
        return assignedTeam;
    }

    // Setters
    public void setStatus(String status) {
        this.status = status;
    }

    // Assign a response team to this incident
    public void assignTeam(ResponseTeam team) {
        this.assignedTeam = team;
    }

    // Display incident information
    public void displayIncident() {

        System.out.println("Incident ID: " + incidentId);
        System.out.println("Type: " + incidentType);
        System.out.println("Location: " + location);
        System.out.println("Description: " + description);
        System.out.println("Priority: " + priority);
        System.out.println("Status: " + status);
        System.out.println("Reported By: " + reportedBy);

        if (assignedTeam == null) {

            System.out.println("Assigned Team: Not assigned");

        } else {

            System.out.println("Assigned Team: "
                    + assignedTeam.getTeamName());

            System.out.println("Team Type: "
                    + assignedTeam.getTeamType());
        }
    }
}
