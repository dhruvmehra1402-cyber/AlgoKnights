package gui;

import database.ProjectDAO;
import database.UserDAO;
import models.Project;
import models.User;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class AdminDashboard extends JFrame {
    private User currentUser;
    private UserDAO userDAO;
    private ProjectDAO projectDAO;
    private JTable usersTable, projectsTable;
    private DefaultTableModel usersTableModel, projectsTableModel;

    public AdminDashboard(User user) {
        this.currentUser = user;
        this.userDAO = new UserDAO();
        this.projectDAO = new ProjectDAO();

        setTitle("Admin Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 600);
        setLocationRelativeTo(null);

        // Menu Bar
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        JMenuItem logoutItem = new JMenuItem("Logout");
        logoutItem.addActionListener(e -> logout());
        fileMenu.add(logoutItem);
        menuBar.add(fileMenu);
        setJMenuBar(menuBar);

        // Tabbed Pane
        JTabbedPane tabbedPane = new JTabbedPane();

        // Users Tab
        tabbedPane.addTab("Users", createUsersTab());

        // Projects Tab
        tabbedPane.addTab("Projects", createProjectsTab());

        // Settings Tab
        tabbedPane.addTab("Settings", createSettingsTab());

        // Metrics Tab
        tabbedPane.addTab("Metrics", createMetricsTab());

        add(tabbedPane);
        setVisible(true);
    }

    private JPanel createUsersTab() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Users Table
        usersTableModel = new DefaultTableModel(new String[]{"ID", "Name", "Email", "Role", "Created Date"}, 0);
        usersTable = new JTable(usersTableModel);
        loadUsersTable();

        JScrollPane scrollPane = new JScrollPane(usersTable);
        panel.add(scrollPane, BorderLayout.CENTER);

        // Buttons
        JPanel buttonPanel = new JPanel();
        JButton addBtn = new JButton("Add User");
        addBtn.addActionListener(e -> addUser());
        JButton deleteBtn = new JButton("Delete User");
        deleteBtn.addActionListener(e -> deleteUser());
        buttonPanel.add(addBtn);
        buttonPanel.add(deleteBtn);

        panel.add(buttonPanel, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel createProjectsTab() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        projectsTableModel = new DefaultTableModel(new String[]{"ID", "Title", "Manager", "Status", "Created Date"}, 0);
        projectsTable = new JTable(projectsTableModel);
        loadProjectsTable();

        JScrollPane scrollPane = new JScrollPane(projectsTable);
        panel.add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        JButton deleteBtn = new JButton("Delete Project");
        deleteBtn.addActionListener(e -> deleteProject());
        buttonPanel.add(deleteBtn);

        panel.add(buttonPanel, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel createSettingsTab() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel settingsLabel = new JLabel("System Settings");
        settingsLabel.setFont(new Font("Arial", Font.BOLD, 16));
        panel.add(settingsLabel);
        panel.add(Box.createVerticalStrut(20));

        JCheckBox enableNotifications = new JCheckBox("Enable Notifications");
        enableNotifications.setSelected(true);
        panel.add(enableNotifications);

        JCheckBox enableLogging = new JCheckBox("Enable Logging");
        enableLogging.setSelected(true);
        panel.add(enableLogging);

        panel.add(Box.createVerticalGlue());
        return panel;
    }

    private JPanel createMetricsTab() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        List<User> adminUsers = userDAO.getUsersByRole("ADMIN");
        List<User> pmUsers = userDAO.getUsersByRole("PROJECT_MANAGER");
        List<User> tmUsers = userDAO.getUsersByRole("TEAM_MEMBER");
        List<Project> allProjects = projectDAO.getAllProjects();

        JLabel metricsLabel = new JLabel("System Metrics");
        metricsLabel.setFont(new Font("Arial", Font.BOLD, 16));
        panel.add(metricsLabel);
        panel.add(Box.createVerticalStrut(20));

        panel.add(new JLabel("Total Admins: " + adminUsers.size()));
        panel.add(new JLabel("Total Project Managers: " + pmUsers.size()));
        panel.add(new JLabel("Total Team Members: " + tmUsers.size()));
        panel.add(new JLabel("Total Projects: " + allProjects.size()));

        panel.add(Box.createVerticalGlue());
        return panel;
    }

    private void loadUsersTable() {
        usersTableModel.setRowCount(0);
        List<User> users = userDAO.getAllUsers();
        for (User user : users) {
            usersTableModel.addRow(new Object[]{
                    user.getId(), user.getName(), user.getEmail(), user.getRole(), user.getCreatedDate()
            });
        }
    }

    private void loadProjectsTable() {
        projectsTableModel.setRowCount(0);
        List<Project> projects = projectDAO.getAllProjects();
        for (Project project : projects) {
            projectsTableModel.addRow(new Object[]{
                    project.getId(), project.getTitle(), project.getManagerName(), project.getStatus(), project.getCreatedDate()
            });
        }
    }

    private void addUser() {
        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        JTextField nameField = new JTextField();
        JTextField emailField = new JTextField();
        JPasswordField passwordField = new JPasswordField();
        JComboBox<String> roleCombo = new JComboBox<>(new String[]{"TEAM_MEMBER", "PROJECT_MANAGER", "ADMIN"});

        panel.add(new JLabel("Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Email:"));
        panel.add(emailField);
        panel.add(new JLabel("Password:"));
        panel.add(passwordField);
        panel.add(new JLabel("Role:"));
        panel.add(roleCombo);

        int result = JOptionPane.showConfirmDialog(this, panel, "Add User", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            User newUser = new User(nameField.getText(), emailField.getText(),
                    new String(passwordField.getPassword()), (String) roleCombo.getSelectedItem());
            if (userDAO.createUser(newUser)) {
                loadUsersTable();
                JOptionPane.showMessageDialog(this, "User added successfully!");
            }
        }
    }

    private void deleteUser() {
        int selectedRow = usersTable.getSelectedRow();
        if (selectedRow >= 0) {
            int userId = (int) usersTableModel.getValueAt(selectedRow, 0);
            if (userDAO.deleteUser(userId)) {
                loadUsersTable();
                JOptionPane.showMessageDialog(this, "User deleted successfully!");
            }
        } else {
            JOptionPane.showMessageDialog(this, "Please select a user to delete!");
        }
    }

    private void deleteProject() {
        int selectedRow = projectsTable.getSelectedRow();
        if (selectedRow >= 0) {
            int projectId = (int) projectsTableModel.getValueAt(selectedRow, 0);
            if (projectDAO.deleteProject(projectId)) {
                loadProjectsTable();
                JOptionPane.showMessageDialog(this, "Project deleted successfully!");
            }
        } else {
            JOptionPane.showMessageDialog(this, "Please select a project to delete!");
        }
    }

    private void logout() {
        new LoginFrame();
        dispose();
    }
}
