
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class TeamDashboardFrame extends JFrame {

    private User user;
    private AuthManager authManager;
    private RescueOpsManager manager;

    private DefaultTableModel tableModel;
    private JTable incidentTable;

    public TeamDashboardFrame(
        User user,
        AuthManager authManager,
        RescueOpsManager manager
    ) {

        this.user = user;
        this.authManager = authManager;
        this.manager = manager;

        setTitle("RescueOps - Response Team Dashboard");
        setSize(1000, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JLabel heading = new JLabel(
            "Response Team Dashboard - " + user.getName()
        );

        heading.setFont(new Font("Arial", Font.BOLD, 22));
        heading.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));

        add(heading, BorderLayout.NORTH);

        String[] columns = {
            "Incident ID",
            "Type",
            "Location",
            "Description",
            "Priority",
            "Status"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        incidentTable = new JTable(tableModel);

        add(new JScrollPane(incidentTable), BorderLayout.CENTER);

        JPanel controls = new JPanel(new FlowLayout());

        JButton updateButton = new JButton("Update Status");
        JButton refreshButton = new JButton("Refresh Assignments");
        JButton logoutButton = new JButton("Logout");

        updateButton.addActionListener(e -> updateStatus());
        refreshButton.addActionListener(e -> refreshIncidents());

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

        controls.add(updateButton);
        controls.add(refreshButton);
        controls.add(logoutButton);

        add(controls, BorderLayout.SOUTH);

        refreshIncidents();
    }

    private void refreshIncidents() {

        tableModel.setRowCount(0);

        ArrayList<Incident> incidents =
            manager.getIncidentsForTeam(user.getTeamId());

        for (int i = 0; i < incidents.size(); i++) {

            Incident incident = incidents.get(i);

            tableModel.addRow(new Object[]{
                incident.getIncidentId(),
                incident.getIncidentType(),
                incident.getLocation(),
                incident.getDescription(),
                incident.getPriority(),
                incident.getStatus()
            });
        }
    }

    private void updateStatus() {

        int row = incidentTable.getSelectedRow();

        if (row == -1) {

            JOptionPane.showMessageDialog(
                this,
                "Please select an assigned incident first."
            );

            return;
        }

        int incidentId = (int) tableModel.getValueAt(row, 0);

        String[] statuses = {
            "In Progress",
            "Resolved"
        };

        String status = (String) JOptionPane.showInputDialog(
            this,
            "Update incident status:",
            "Incident Progress",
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

        JOptionPane.showMessageDialog(
            this,
            "Incident status updated successfully!"
        );
    }
}
