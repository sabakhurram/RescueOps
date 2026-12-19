
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class UserDashboardFrame extends JFrame {

    private User user;
    private AuthManager authManager;
    private RescueOpsManager manager;

    private JTextField locationField;
    private JTextArea descriptionArea;
    private JComboBox<String> typeBox;
    private JComboBox<String> priorityBox;

    private DefaultTableModel tableModel;
    private JTable incidentTable;

    public UserDashboardFrame(
        User user,
        AuthManager authManager,
        RescueOpsManager manager
    ) {

        this.user = user;
        this.authManager = authManager;
        this.manager = manager;

        setTitle("RescueOps - User Dashboard");
        setSize(950, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new BorderLayout(15, 15));

        JLabel heading = new JLabel(
            "Welcome, " + user.getName() + " - Emergency Dashboard"
        );

        heading.setFont(new Font("Arial", Font.BOLD, 22));
        heading.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));

        add(heading, BorderLayout.NORTH);

        JPanel mainPanel = new JPanel(new GridLayout(1, 2, 15, 15));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 15, 15, 15));

        mainPanel.add(createReportPanel());
        mainPanel.add(createIncidentPanel());

        add(mainPanel, BorderLayout.CENTER);

        // Logout button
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

                new LoginFrame(
                    authManager,
                    manager
                ).setVisible(true);
            }
        });

        JPanel bottomPanel = new JPanel(
            new FlowLayout(FlowLayout.RIGHT)
        );

        bottomPanel.add(logoutButton);

        add(bottomPanel, BorderLayout.SOUTH);
    }

    private JPanel createReportPanel() {

        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBorder(BorderFactory.createTitledBorder(
            "Report an Emergency"
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;

        typeBox = new JComboBox<>(
            new String[]{"Medical", "Fire", "Traffic"}
        );

        locationField = new JTextField(18);

        descriptionArea = new JTextArea(5, 18);
        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);

        priorityBox = new JComboBox<>(
            new String[]{"Low", "Medium", "High", "Critical"}
        );

        addField(panel, gbc, 0, "Emergency Type:", typeBox);
        addField(panel, gbc, 1, "Location:", locationField);
        addField(panel, gbc, 2, "Description:",
            new JScrollPane(descriptionArea));
        addField(panel, gbc, 3, "Priority:", priorityBox);

        JButton submitButton = new JButton("Submit Emergency");
        submitButton.addActionListener(e -> reportIncident());

        gbc.gridx = 0;
        gbc.gridy = 4;
        gbc.gridwidth = 2;

        panel.add(submitButton, gbc);

        return panel;
    }

    private void addField(
        JPanel panel,
        GridBagConstraints gbc,
        int row,
        String label,
        Component field
    ) {

        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = row;
        panel.add(new JLabel(label), gbc);

        gbc.gridx = 1;
        panel.add(field, gbc);
    }

    private JPanel createIncidentPanel() {

        JPanel panel = new JPanel(new BorderLayout(5, 10));

        panel.setBorder(BorderFactory.createTitledBorder(
            "My Reported Emergencies"
        ));

        String[] columns = {
            "ID", "Type", "Location", "Priority", "Status", "Assigned Team"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        incidentTable = new JTable(tableModel);

        panel.add(new JScrollPane(incidentTable), BorderLayout.CENTER);

        JButton refreshButton = new JButton("Refresh");
        refreshButton.addActionListener(e -> refreshIncidents());

        panel.add(refreshButton, BorderLayout.SOUTH);

        refreshIncidents();

        return panel;
    }

    private void reportIncident() {

        String location = locationField.getText().trim();
        String description = descriptionArea.getText().trim();

        if (location.isEmpty() || description.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Please enter both location and description."
            );

            return;
        }

        try {

            Incident incident = new Incident(
                manager.getNextIncidentId(),
                (String) typeBox.getSelectedItem(),
                location,
                description,
                (String) priorityBox.getSelectedItem(),
                "Reported",
                user.getEmail()
            );

            manager.registerIncident(incident);

            JOptionPane.showMessageDialog(
                this,
                "Emergency reported successfully!\nIncident ID: "
                    + incident.getIncidentId()
            );

            locationField.setText("");
            descriptionArea.setText("");

            refreshIncidents();

        } catch (IllegalArgumentException ex) {

            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void refreshIncidents() {

        tableModel.setRowCount(0);

        ArrayList<Incident> incidents =
            manager.getIncidentsForUser(user.getEmail());

        for (int i = 0; i < incidents.size(); i++) {

            Incident incident = incidents.get(i);

            String teamName = "Not Assigned";

            if (incident.getAssignedTeam() != null) {
                teamName = incident.getAssignedTeam().getTeamName();
            }

            tableModel.addRow(new Object[]{
                incident.getIncidentId(),
                incident.getIncidentType(),
                incident.getLocation(),
                incident.getPriority(),
                incident.getStatus(),
                teamName
            });
        }
    }
}
