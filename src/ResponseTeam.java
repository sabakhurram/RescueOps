
public class ResponseTeam {

    private int teamId;
    private String teamName;
    private String teamType;
    private String assignedLocation;

    public ResponseTeam(int teamId, String teamName,
                        String teamType, String assignedLocation) {

        this.teamId = teamId;
        this.teamName = teamName;
        this.teamType = teamType;
        this.assignedLocation = assignedLocation;
    }

    // Getters
    public int getTeamId() {
        return teamId;
    }

    public String getTeamName() {
        return teamName;
    }

    public String getTeamType() {
        return teamType;
    }

    public String getAssignedLocation() {
        return assignedLocation;
    }

    // Display team details
    public void displayTeam() {

        System.out.println("Team ID: " + teamId);
        System.out.println("Team Name: " + teamName);
        System.out.println("Team Type: " + teamType);
        System.out.println("Assigned Location: " + assignedLocation);
    }

    // Method overloading
    public void assignTeam(String location) {
        System.out.println("Team assigned to: " + location);
    }

    public void assignTeam(String location, String priority) {
        System.out.println("Team assigned to: " + location);
        System.out.println("Incident priority: " + priority);
    }

    // Method for overriding
    public void respondToIncident() {
        System.out.println("Response team is handling an emergency.");
    }
}


// =====================================
// MEDICAL TEAM
// =====================================

class MedicalTeam extends ResponseTeam {

    private int doctorsCount;
    private int paramedicsCount;

    public MedicalTeam(int teamId, String teamName,
                       String assignedLocation,
                       int doctorsCount, int paramedicsCount) {

        super(teamId, teamName, "Medical", assignedLocation);

        this.doctorsCount = doctorsCount;
        this.paramedicsCount = paramedicsCount;
    }

    public int getDoctorsCount() {
        return doctorsCount;
    }

    public int getParamedicsCount() {
        return paramedicsCount;
    }

    public void displayMedicalTeam() {

        displayTeam();

        System.out.println("Doctors: " + doctorsCount);
        System.out.println("Paramedics: " + paramedicsCount);
    }

    @Override
    public void respondToIncident() {
        System.out.println("Medical team is providing emergency medical assistance.");
    }
}


// =====================================
// FIREFIGHTER TEAM
// =====================================

class FirefighterTeam extends ResponseTeam {

    private int firefightersCount;
    private String equipmentType;

    public FirefighterTeam(int teamId, String teamName,
                           String assignedLocation,
                           int firefightersCount,
                           String equipmentType) {

        super(teamId, teamName, "Firefighting", assignedLocation);

        this.firefightersCount = firefightersCount;
        this.equipmentType = equipmentType;
    }

    public int getFirefightersCount() {
        return firefightersCount;
    }

    public String getEquipmentType() {
        return equipmentType;
    }

    public void displayFirefighterTeam() {

        displayTeam();

        System.out.println("Firefighters: " + firefightersCount);
        System.out.println("Equipment: " + equipmentType);
    }

    @Override
    public void respondToIncident() {
        System.out.println("Firefighter team is controlling the fire and rescuing people.");
    }
}

// =====================================
// TRAFFIC RESPONSE TEAM
// =====================================

class TrafficTeam extends ResponseTeam {

    private int officersCount;
    private String equipmentType;

    public TrafficTeam(int teamId, String teamName,
                       String assignedLocation,
                       int officersCount,
                       String equipmentType) {

        super(teamId, teamName, "Traffic", assignedLocation);

        this.officersCount = officersCount;
        this.equipmentType = equipmentType;
    }

    // Getters
    public int getOfficersCount() {
        return officersCount;
    }

    public String getEquipmentType() {
        return equipmentType;
    }

    // Display traffic team details
    public void displayTrafficTeam() {

        displayTeam();

        System.out.println("Traffic Officers: " + officersCount);
        System.out.println("Equipment: " + equipmentType);
    }

    @Override
    public void respondToIncident() {
        System.out.println("Traffic team is managing traffic and assisting accident victims.");
    }
}
