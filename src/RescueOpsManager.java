
import java.util.ArrayList;
import java.io.File;
import java.io.FileWriter;
import java.io.FileReader;
import java.io.BufferedWriter;
import java.io.BufferedReader;
import java.io.IOException;

public class RescueOpsManager {

    private ArrayList<Incident> incidents = new ArrayList<>();
    private ArrayList<ResponseTeam> teams = new ArrayList<>();

    // =====================================
    // INCIDENT MANAGEMENT
    // =====================================

    public void registerIncident(Incident incident) {

        for (int i = 0; i < incidents.size(); i++) {
            if (incidents.get(i).getIncidentId()
                    == incident.getIncidentId()) {
                System.out.println("Incident ID already exists!");
                return;
            }
        }

        incidents.add(incident);
        System.out.println("Incident registered successfully!");
        saveData();
    }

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

    public void searchIncident(int searchId) {

        for (int i = 0; i < incidents.size(); i++) {
            if (incidents.get(i).getIncidentId() == searchId) {
                incidents.get(i).displayIncident();
                return;
            }
        }

        System.out.println("Incident not found.");
    }

    public void updateIncidentStatus(int searchId, String newStatus) {

        if (!newStatus.equalsIgnoreCase("Reported")
                && !newStatus.equalsIgnoreCase("In Progress")
                && !newStatus.equalsIgnoreCase("Resolved")) {

            System.out.println("Invalid status!");
            return;
        }

        for (int i = 0; i < incidents.size(); i++) {

            if (incidents.get(i).getIncidentId() == searchId) {

                incidents.get(i).setStatus(newStatus);
                System.out.println("Incident status updated.");
                saveData();
                return;
            }
        }

        System.out.println("Incident not found.");
    }

    // Retrieve incidents reported by a particular user
    public ArrayList<Incident> getIncidentsForUser(String email) {

        ArrayList<Incident> userIncidents = new ArrayList<>();

        for (int i = 0; i < incidents.size(); i++) {

            if (incidents.get(i).getReportedBy()
                    .equalsIgnoreCase(email)) {

                userIncidents.add(incidents.get(i));
            }
        }

        return userIncidents;
    }

    // Retrieve incidents assigned to a particular team
    public ArrayList<Incident> getIncidentsForTeam(int teamId) {

        ArrayList<Incident> teamIncidents = new ArrayList<>();

        for (int i = 0; i < incidents.size(); i++) {

            ResponseTeam assignedTeam =
                    incidents.get(i).getAssignedTeam();

            if (assignedTeam != null
                    && assignedTeam.getTeamId() == teamId) {

                teamIncidents.add(incidents.get(i));
            }
        }

        return teamIncidents;
    }

    // =====================================
    // RESPONSE TEAM MANAGEMENT
    // =====================================

    public void registerTeam(ResponseTeam team) {

        for (int i = 0; i < teams.size(); i++) {

            if (teams.get(i).getTeamId() == team.getTeamId()) {
                System.out.println("Team ID already exists!");
                return;
            }
        }

        teams.add(team);
        System.out.println("Response team registered!");
        saveData();
    }

    public void displayAllTeams() {

        if (teams.isEmpty()) {
            System.out.println("No response teams available.");
            return;
        }

        for (int i = 0; i < teams.size(); i++) {
            System.out.println("\nTeam " + (i + 1));
            teams.get(i).displayTeam();
        }
    }

    public boolean hasTeamType(String teamType) {

        for (int i = 0; i < teams.size(); i++) {

            if (teams.get(i).getTeamType()
                    .equalsIgnoreCase(teamType)) {
                return true;
            }
        }

        return false;
    }

    // =====================================
    // INCIDENT-TEAM ASSIGNMENT
    // =====================================

    public void assignTeamToIncident(int incidentId, int teamId) {

        Incident selectedIncident = null;
        ResponseTeam selectedTeam = null;

        for (int i = 0; i < incidents.size(); i++) {

            if (incidents.get(i).getIncidentId() == incidentId) {
                selectedIncident = incidents.get(i);
                break;
            }
        }

        if (selectedIncident == null) {
            System.out.println("Incident not found!");
            return;
        }

        for (int i = 0; i < teams.size(); i++) {

            if (teams.get(i).getTeamId() == teamId) {
                selectedTeam = teams.get(i);
                break;
            }
        }

        if (selectedTeam == null) {
            System.out.println("Response team not found!");
            return;
        }

        String incidentType = selectedIncident.getIncidentType();
        String teamType = selectedTeam.getTeamType();

        boolean compatible = false;

        if (incidentType.equalsIgnoreCase(teamType)) {
            compatible = true;
        }

        if (incidentType.equalsIgnoreCase("Fire")
                && teamType.equalsIgnoreCase("Firefighting")) {
            compatible = true;
        }

        if (!compatible) {
            System.out.println("Assignment failed!");
            System.out.println("This team is not suitable for this incident.");
            return;
        }

        selectedIncident.assignTeam(selectedTeam);
        selectedIncident.setStatus("In Progress");

        System.out.println("Team assigned successfully!");
        saveData();
    }

    // =====================================
    // FILE STORAGE
    // =====================================

    public void saveData() {

        File folder = new File("data");

        if (!folder.exists()) {
            folder.mkdirs();
        }

        try {
            saveTeams();
            saveIncidents();

        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    private void saveTeams() throws IOException {

        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter("data/teams.txt"))) {

            for (int i = 0; i < teams.size(); i++) {

                ResponseTeam team = teams.get(i);
                String record = "";

                if (team instanceof MedicalTeam) {

                    MedicalTeam medical = (MedicalTeam) team;

                    record = "MEDICAL|" +
                            team.getTeamId() + "|" +
                            cleanField(team.getTeamName()) + "|" +
                            cleanField(team.getAssignedLocation()) + "|" +
                            medical.getDoctorsCount() + "|" +
                            medical.getParamedicsCount();

                } else if (team instanceof FirefighterTeam) {

                    FirefighterTeam firefighter =
                            (FirefighterTeam) team;

                    record = "FIREFIGHTER|" +
                            team.getTeamId() + "|" +
                            cleanField(team.getTeamName()) + "|" +
                            cleanField(team.getAssignedLocation()) + "|" +
                            firefighter.getFirefightersCount() + "|" +
                            cleanField(firefighter.getEquipmentType());

                } else if (team instanceof TrafficTeam) {

                    TrafficTeam traffic = (TrafficTeam) team;

                    record = "TRAFFIC|" +
                            team.getTeamId() + "|" +
                            cleanField(team.getTeamName()) + "|" +
                            cleanField(team.getAssignedLocation()) + "|" +
                            traffic.getOfficersCount() + "|" +
                            cleanField(traffic.getEquipmentType());
                }

                if (!record.isEmpty()) {
                    writer.write(record);
                    writer.newLine();
                }
            }
        }
    }

    // Save reporter email and assigned team ID
    private void saveIncidents() throws IOException {

        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter("data/incidents.txt"))) {

            for (int i = 0; i < incidents.size(); i++) {

                Incident incident = incidents.get(i);

                int assignedTeamId = 0;

                if (incident.getAssignedTeam() != null) {
                    assignedTeamId =
                            incident.getAssignedTeam().getTeamId();
                }

                writer.write(
                    incident.getIncidentId() + "|" +
                    cleanField(incident.getIncidentType()) + "|" +
                    cleanField(incident.getLocation()) + "|" +
                    cleanField(incident.getDescription()) + "|" +
                    cleanField(incident.getPriority()) + "|" +
                    cleanField(incident.getStatus()) + "|" +
                    cleanField(incident.getReportedBy()) + "|" +
                    assignedTeamId
                );

                writer.newLine();
            }
        }
    }

    private String cleanField(String value) {

        return value.replace("|", "/")
                    .replace("\n", " ")
                    .replace("\r", " ");
    }

    // =====================================
    // LOAD DATA FROM FILES
    // =====================================

    public void loadData() {

        File folder = new File("data");

        if (!folder.exists()) {
            folder.mkdirs();
        }

        teams.clear();
        incidents.clear();

        loadTeams();
        loadIncidents();

        System.out.println("\nSaved data loaded successfully!");
        System.out.println("Teams loaded: " + teams.size());
        System.out.println("Incidents loaded: " + incidents.size());
    }

    private void loadTeams() {

        File file = new File("data/teams.txt");

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(
                new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                try {

                    String[] data = line.split("\\|", -1);

                    if (data.length != 6) {
                        continue;
                    }

                    int id = Integer.parseInt(data[1]);
                    String name = data[2];
                    String location = data[3];

                    if (data[0].equals("MEDICAL")) {

                        teams.add(new MedicalTeam(
                            id, name, location,
                            Integer.parseInt(data[4]),
                            Integer.parseInt(data[5])
                        ));

                    } else if (data[0].equals("FIREFIGHTER")) {

                        teams.add(new FirefighterTeam(
                            id, name, location,
                            Integer.parseInt(data[4]),
                            data[5]
                        ));

                    } else if (data[0].equals("TRAFFIC")) {

                        teams.add(new TrafficTeam(
                            id, name, location,
                            Integer.parseInt(data[4]),
                            data[5]
                        ));
                    }

                } catch (Exception e) {
                    System.out.println("Invalid team record skipped.");
                }
            }

        } catch (IOException e) {
            System.out.println("Error loading teams: " + e.getMessage());
        }
    }

    private void loadIncidents() {

        File file = new File("data/incidents.txt");

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader = new BufferedReader(
                new FileReader(file))) {

            String line;

            while ((line = reader.readLine()) != null) {

                try {

                    String[] data = line.split("\\|", -1);

                    // Support old seven-field and new eight-field records
                    if (data.length != 7 && data.length != 8) {
                        continue;
                    }

                    int id = Integer.parseInt(data[0]);

                    String reporter = "Guest";
                    int assignedTeamId;

                    if (data.length == 8) {
                        reporter = data[6];
                        assignedTeamId = Integer.parseInt(data[7]);
                    } else {
                        assignedTeamId = Integer.parseInt(data[6]);
                    }

                    Incident incident = new Incident(
                        id,
                        data[1],
                        data[2],
                        data[3],
                        data[4],
                        data[5],
                        reporter
                    );

                    // Reconnect assigned team
                    for (int i = 0; i < teams.size(); i++) {

                        if (teams.get(i).getTeamId() == assignedTeamId
                                && assignedTeamId != 0) {

                            incident.assignTeam(teams.get(i));
                            break;
                        }
                    }

                    incidents.add(incident);

                } catch (Exception e) {
                    System.out.println("Invalid incident record skipped.");
                }
            }

        } catch (IOException e) {
            System.out.println("Error loading incidents: " + e.getMessage());
        }
    }

    public int getTeamCount() {
        return teams.size();
    }
    // Return all registered response teams
public ArrayList<ResponseTeam> getAllTeams() {
    return teams;
}

// Return all registered incidents
public ArrayList<Incident> getAllIncidents() {
    return incidents;
}

// Generate the next available incident ID
public int getNextIncidentId() {

    int highestId = 0;

    for (int i = 0; i < incidents.size(); i++) {

        if (incidents.get(i).getIncidentId() > highestId) {
            highestId = incidents.get(i).getIncidentId();
        }
    }

    return highestId + 1;
}
}
