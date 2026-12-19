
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
                System.out.println("Error: This incident ID already exists!");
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
                saveData();
                break;
            }
        }

        if (!found) {
            System.out.println("Incident not found. Status not updated.");
        }
    }

    // =====================================
    // RESPONSE TEAM MANAGEMENT
    // =====================================

    public void registerTeam(ResponseTeam team) {

        for (int i = 0; i < teams.size(); i++) {
            if (teams.get(i).getTeamId() == team.getTeamId()) {
                System.out.println("Error: This team ID already exists!");
                return;
            }
        }

        teams.add(team);
        System.out.println("Response team registered successfully!");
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

    // Check whether a team type already exists
    public boolean hasTeamType(String teamType) {

        for (int i = 0; i < teams.size(); i++) {
            if (teams.get(i).getTeamType().equalsIgnoreCase(teamType)) {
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

        // Find incident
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

        // Find team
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

        // Check team compatibility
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

        System.out.println("\nTeam assigned successfully!");
        System.out.println("Incident: " + selectedIncident.getIncidentId());
        System.out.println("Assigned Team: " + selectedTeam.getTeamName());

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

    // Save all three types of teams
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

                    FirefighterTeam firefighter = (FirefighterTeam) team;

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

    // Save all incidents
    private void saveIncidents() throws IOException {

        try (BufferedWriter writer = new BufferedWriter(
                new FileWriter("data/incidents.txt"))) {

            for (int i = 0; i < incidents.size(); i++) {

                Incident incident = incidents.get(i);

                int assignedTeamId = 0;

                if (incident.getAssignedTeam() != null) {
                    assignedTeamId = incident.getAssignedTeam().getTeamId();
                }

                writer.write(
                    incident.getIncidentId() + "|" +
                    cleanField(incident.getIncidentType()) + "|" +
                    cleanField(incident.getLocation()) + "|" +
                    cleanField(incident.getDescription()) + "|" +
                    cleanField(incident.getPriority()) + "|" +
                    cleanField(incident.getStatus()) + "|" +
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

    // Load teams before incidents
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

                        MedicalTeam team = new MedicalTeam(
                            id, name, location,
                            Integer.parseInt(data[4]),
                            Integer.parseInt(data[5])
                        );

                        teams.add(team);

                    } else if (data[0].equals("FIREFIGHTER")) {

                        FirefighterTeam team = new FirefighterTeam(
                            id, name, location,
                            Integer.parseInt(data[4]),
                            data[5]
                        );

                        teams.add(team);

                    } else if (data[0].equals("TRAFFIC")) {

                        TrafficTeam team = new TrafficTeam(
                            id, name, location,
                            Integer.parseInt(data[4]),
                            data[5]
                        );

                        teams.add(team);
                    }

                } catch (Exception e) {
                    System.out.println("Invalid team record skipped.");
                }
            }

        } catch (IOException e) {
            System.out.println("Error loading teams: " + e.getMessage());
        }
    }

    // Load incidents and reconnect assigned teams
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

                    if (data.length != 7) {
                        continue;
                    }

                    int id = Integer.parseInt(data[0]);

                    Incident incident = new Incident(
                        id,
                        data[1],
                        data[2],
                        data[3],
                        data[4],
                        data[5]
                    );

                    int assignedTeamId = Integer.parseInt(data[6]);

                    // Reconnect the assigned team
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
}
