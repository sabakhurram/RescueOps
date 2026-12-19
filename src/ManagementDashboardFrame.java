
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class ManagementDashboardFrame extends JFrame {

    private User user;
    private AuthManager authManager;
    private RescueOpsManager manager;

    private DefaultTableModel incidentModel;
    private DefaultTableModel teamModel;

    private JTable incidentTable;
    private JTable teamTable;

    public ManagementDashboardFrame(
        User user,
        AuthManager authManager,
        RescueOpsManager manager
    ) {

        this.user = user;
        this.authManager = authManager;
        this.manager = manager;

        setTitle("RescueOps - Management Dashboard");
        setSize(1050, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JLabel heading = new JLabel(
            "Management Dashboard - Welcome, " + user.getName()
        );

        heading.setFont(new Font("Arial", Font.BOLD, 22));
        heading.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));

        add(heading, BorderLayout.NORTH);

        JTabbedPane tabs = new JTabbedPane();

        tabs.addTab("Incidents", createIncidentPanel());
        tabs.addTab("Response Teams", createTeamPanel());

        add(tabs, BorderLayout.CENTER);

        JButton logoutButton = new JButton("Logout");

        logoutButton.addActionListener(e -> {

            int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to logout?",
                "Logout",
                JOptionPane.YES_NO_OPTION
            );

            if (choice == JOptionPane.YES_OPTION) {
                dispose();
                new LoginFrame(authManager, manager).setVisible(true);
            }
        });

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.add(logoutButton);

        add(bottomPanel, BorderLayout.SOUTH);

        refreshIncidents();
        refreshTeams();
    }

    private JPanel createIncidentPanel() {

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] columns = {
            "ID", "Type", "Location", "Priority",
            "Status", "Reported By", "Assigned Team"
        };

        incidentModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        incidentTable = new JTable(incidentModel);

        panel.add(new JScrollPane(incidentTable), BorderLayout.CENTER);

        JPanel controls = new JPanel(new FlowLayout());

        JButton assignButton = new JButton("Assign Team");
        JButton statusButton = new JButton("Update Status");
        JButton refreshButton = new JButton("Refresh");

        assignButton.addActionListener(e -> assignTeam());
        statusButton.addActionListener(e -> updateStatus());
        refreshButton.addActionListener(e -> refreshIncidents());

        controls.add(assignButton);
        controls.add(statusButton);
        controls.add(refreshButton);

        panel.add(controls, BorderLayout.SOUTH);

        return panel;
    }

    private JPanel createTeamPanel() {

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] columns = {
            "Team ID", "Team Name", "Team Type", "Location"
        };

        teamModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        teamTable = new JTable(teamModel);

        panel.add(new JScrollPane(teamTable), BorderLayout.CENTER);

        JButton refreshButton = new JButton("Refresh Teams");

        refreshButton.addActionListener(e -> refreshTeams());

        panel.add(refreshButton, BorderLayout.SOUTH);

        return panel;
    }

    private void refreshIncidents() {

        incidentModel.setRowCount(0);

        ArrayList<Incident> incidents = manager.getAllIncidents();

        for (int i = 0; i < incidents.size(); i++) {

            Incident incident = incidents.get(i);

            String teamName = "Not Assigned";

            if (incident.getAssignedTeam() != null) {
                teamName = incident.getAssignedTeam().getTeamName();
            }

            incidentModel.addRow(new Object[]{
                incident.getIncidentId(),
                incident.getIncidentType(),
                incident.getLocation(),
                incident.getPriority(),
                incident.getStatus(),
                incident.getReportedBy(),
                teamName
            });
        }
    }

    private void refreshTeams() {

        teamModel.setRowCount(0);

        ArrayList<ResponseTeam> teams = manager.getAllTeams();

        for (int i = 0; i < teams.size(); i++) {

            ResponseTeam team = teams.get(i);

            teamModel.addRow(new Object[]{
                team.getTeamId(),
                team.getTeamName(),
                team.getTeamType(),
                team.getAssignedLocation()
            });
        }
    }

    private void assignTeam() {

        int row = incidentTable.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(
                this,
                "Please select an incident first.",
                "No Incident Selected",
                JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        int incidentId = (int) incidentModel.getValueAt(row, 0);

        ArrayList<ResponseTeam> teams = manager.getAllTeams();

        if (teams.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "No response teams are available.",
                "No Teams Found",
                JOptionPane.WARNING_MESSAGE
            );

            return;
        }

        String[] teamOptions = new String[teams.size()];

        for (int i = 0; i < teams.size(); i++) {

            teamOptions[i] =
                teams.get(i).getTeamId() + " - "
                + teams.get(i).getTeamName()
                + " (" + teams.get(i).getTeamType() + ")";
        }

        String selectedTeam = (String) JOptionPane.showInputDialog(
            this,
            "Select a response team:",
            "Assign Response Team",
            JOptionPane.QUESTION_MESSAGE,
            null,
            teamOptions,
            teamOptions[0]
        );

        if (selectedTeam == null) {
            return;
        }

        int teamId = Integer.parseInt(selectedTeam.split(" - ")[0]);

        ResponseTeam selectedTeamObject = null;

        for (int i = 0; i < teams.size(); i++) {

            if (teams.get(i).getTeamId() == teamId) {
                selectedTeamObject = teams.get(i);
                break;
            }
        }

        Incident selectedIncident = null;

        ArrayList<Incident> incidents = manager.getAllIncidents();

        for (int i = 0; i < incidents.size(); i++) {

            if (incidents.get(i).getIncidentId() == incidentId) {
                selectedIncident = incidents.get(i);
                break;
            }
        }

        if (selectedIncident != null && selectedTeamObject != null) {

            String incidentType = selectedIncident.getIncidentType();
            String teamType = selectedTeamObject.getTeamType();

            boolean compatible =
                incidentType.equalsIgnoreCase(teamType)
                || (incidentType.equalsIgnoreCase("Fire")
                    && teamType.equalsIgnoreCase("Firefighting"));

            if (!compatible) {

                JOptionPane.showMessageDialog(
                    this,
                    "Assignment Failed!\n\n"
                    + "Incident Type: " + incidentType
                    + "\nSelected Team: " + teamType
                    + "\n\nPlease select a suitable response team.",
                    "Invalid Team Assignment",
                    JOptionPane.ERROR_MESSAGE
                );

                return;
            }

            manager.assignTeamToIncident(incidentId, teamId);

            refreshIncidents();

            JOptionPane.showMessageDialog(
                this,
                "Response team assigned successfully!",
                "Assignment Successful",
                JOptionPane.INFORMATION_MESSAGE
            );
        }
    }

    private void updateStatus() {

        int row = incidentTable.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(
                this,
                "Please select an incident first."
            );

            return;
        }

        int incidentId = (int) incidentModel.getValueAt(row, 0);

        String[] statuses = {
            "Reported", "In Progress", "Resolved"
        };

        String status = (String) JOptionPane.showInputDialog(
            this,
            "Select the new status:",
            "Update Incident Status",
            JOptionPane.QUESTION_MESSAGE,
            null,
            statuses,
            statuses[0]
        );

        if (status == null) {
            return;
        }

        manager.updateIncidentStatus(incidentId, status);

        refreshIncidents();
    }
}
