package gui;

import database.UserDAO;
import database.TaskDAO;
import models.User;
import models.Task;
import models.Project;
import database.ProjectDAO;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class TeamMemberDashboard extends JFrame {
    private User currentUser;
    private UserDAO userDAO;
    private TaskDAO taskDAO;
    private ProjectDAO projectDAO;
    private JTabbedPane tabbedPane;
    private JTable tasksTable;
    private DefaultTableModel tasksTableModel;

    public TeamMemberDashboard(User user) {
        this.currentUser = user;
        this.userDAO = new UserDAO();
        this.taskDAO = new TaskDAO();
        this.projectDAO = new ProjectDAO();

        setTitle("Project Management Tool - Team Member Dashboard");
        setSize(1000, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Create tabbed pane
        tabbedPane = new JTabbedPane();

        // Task List Tab
        tabbedPane.addTab("My Tasks", createTaskListPanel());

        // Project Details Tab
        tabbedPane.addTab("Project Details", createProjectDetailsPanel());

        // Profile Management Tab
        tabbedPane.addTab("Profile", createProfilePanel());

        // Activity Feed Tab
        tabbedPane.addTab("Activity Feed", createActivityFeedPanel());

        add(tabbedPane);

        // Menu bar
        createMenuBar();

        setVisible(true);
    }

    private JPanel createTaskListPanel() {
        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Table
        tasksTableModel = new DefaultTableModel(new String[]{"ID", "Project", "Title", "Priority", "Status", "Due Date"}, 0);
        tasksTable = new JTable(tasksTableModel);
        JScrollPane scrollPane = new JScrollPane(tasksTable);

        // Button panel
        JPanel buttonPanel = new JPanel();
        JButton updateButton = new JButton("Update Status");
        JButton viewDetailsButton = new JButton("View Details");
        JButton refreshButton = new JButton("Refresh");

        updateButton.addActionListener(e -> showUpdateTaskStatusDialog());
        viewDetailsButton.addActionListener(e -> viewTaskDetails());
        refreshButton.addActionListener(e -> loadTasksTable());

        buttonPanel.add(updateButton);
        buttonPanel.add(viewDetailsButton);
        buttonPanel.add(refreshButton);

        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        loadTasksTable();
        return panel;
    }

    private JPanel createProjectDetailsPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel titleLabel = new JLabel("Assigned Projects");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        panel.add(titleLabel);
        panel.add(Box.createVerticalStrut(20));

        // Get all projects and find ones where user has tasks
        List<Task> userTasks = taskDAO.getTasksByUser(currentUser.getId());
        java.util.Set<Integer> projectIds = new java.util.HashSet<>();
        for (Task task : userTasks) {
            projectIds.add(task.getProjectId());
        }

        for (Integer projectId : projectIds) {
            Project project = projectDAO.getProjectById(projectId);
            if (project != null) {
                JPanel projectPanel = new JPanel();
                projectPanel.setLayout(new BoxLayout(projectPanel, BoxLayout.Y_AXIS));
                projectPanel.setBorder(BorderFactory.createTitledBorder(project.getTitle()));

                JLabel descLabel = new JLabel("Description: " + project.getDescription());
                JLabel startLabel = new JLabel("Start Date: " + project.getStartDate());
                JLabel endLabel = new JLabel("End Date: " + project.getEndDate());
                JLabel statusLabel = new JLabel("Status: " + project.getStatus());

                projectPanel.add(descLabel);
                projectPanel.add(Box.createVerticalStrut(5));
                projectPanel.add(startLabel);
                projectPanel.add(Box.createVerticalStrut(5));
                projectPanel.add(endLabel);
                projectPanel.add(Box.createVerticalStrut(5));
                projectPanel.add(statusLabel);

                panel.add(projectPanel);
                panel.add(Box.createVerticalStrut(15));
            }
        }

        panel.add(Box.createVerticalGlue());
        return panel;
    }

    private JPanel createProfilePanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel titleLabel = new JLabel("My Profile");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        panel.add(titleLabel);
        panel.add(Box.createVerticalStrut(20));

        // Profile fields
        JTextField nameField = new JTextField(currentUser.getName());
        JTextField emailField = new JTextField(currentUser.getEmail());
        JPasswordField passwordField = new JPasswordField();
        JLabel roleLabel = new JLabel("Role: " + currentUser.getRole());

        nameField.setMaximumSize(new Dimension(300, 30));
        emailField.setMaximumSize(new Dimension(300, 30));
        passwordField.setMaximumSize(new Dimension(300, 30));

        panel.add(new JLabel("Name:"));
        panel.add(nameField);
        panel.add(Box.createVerticalStrut(10));
        panel.add(new JLabel("Email:"));
        panel.add(emailField);
        panel.add(Box.createVerticalStrut(10));
        panel.add(new JLabel("New Password (leave empty to keep current):"));
        panel.add(passwordField);
        panel.add(Box.createVerticalStrut(10));
        panel.add(roleLabel);
        panel.add(Box.createVerticalStrut(20));

        JButton updateButton = new JButton("Update Profile");
        updateButton.setMaximumSize(new Dimension(150, 30));
        updateButton.addActionListener(e -> updateProfile(nameField.getText(), emailField.getText(), 
                                                         new String(passwordField.getPassword())));
        panel.add(updateButton);
        panel.add(Box.createVerticalGlue());

        return panel;
    }

    private JPanel createActivityFeedPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel titleLabel = new JLabel("Activity Feed");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 16));
        panel.add(titleLabel);
        panel.add(Box.createVerticalStrut(20));

        // Activity items
        List<Task> tasks = taskDAO.getTasksByUser(currentUser.getId());
        
        if (tasks.isEmpty()) {
            JLabel noTasksLabel = new JLabel("No tasks assigned yet.");
            panel.add(noTasksLabel);
        } else {
            for (Task task : tasks) {
                Project project = projectDAO.getProjectById(task.getProjectId());
                String activityText = "Task: " + task.getTitle() + " | Project: " + project.getTitle() + 
                                    " | Status: " + task.getStatus() + " | Due: " + task.getDueDate();
                JLabel activityLabel = new JLabel(activityText);
                activityLabel.setFont(new Font("Arial", Font.PLAIN, 12));
                panel.add(activityLabel);
                panel.add(Box.createVerticalStrut(8));
            }
        }

        panel.add(Box.createVerticalGlue());
        return panel;
    }

    private void loadTasksTable() {
        tasksTableModel.setRowCount(0);
        List<Task> tasks = taskDAO.getTasksByUser(currentUser.getId());
        for (Task task : tasks) {
            Project project = projectDAO.getProjectById(task.getProjectId());
            String projectName = project != null ? project.getTitle() : "Unknown";
            tasksTableModel.addRow(new Object[]{task.getId(), projectName, task.getTitle(), 
                                               task.getPriority(), task.getStatus(), task.getDueDate()});
        }
    }

    private void showUpdateTaskStatusDialog() {
        int selectedRow = tasksTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a task to update!");
            return;
        }

        int taskId = (int) tasksTableModel.getValueAt(selectedRow, 0);
        Task task = taskDAO.getTaskById(taskId);

        JComboBox<String> statusCombo = new JComboBox<>(new String[]{"PENDING", "IN_PROGRESS", "COMPLETED"});
        statusCombo.setSelectedItem(task.getStatus());

        JPanel panel = new JPanel(new GridLayout(1, 2, 10, 10));
        panel.add(new JLabel("Update Status:"));
        panel.add(statusCombo);

        int result = JOptionPane.showConfirmDialog(this, panel, "Update Task Status", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            task.setStatus((String) statusCombo.getSelectedItem());
            if (taskDAO.updateTask(task)) {
                JOptionPane.showMessageDialog(this, "Task status updated successfully!");
                loadTasksTable();
            }
        }
    }

    private void viewTaskDetails() {
        int selectedRow = tasksTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a task!");
            return;
        }

        int taskId = (int) tasksTableModel.getValueAt(selectedRow, 0);
        Task task = taskDAO.getTaskById(taskId);
        Project project = projectDAO.getProjectById(task.getProjectId());

        String details = "Task: " + task.getTitle() + "\n\n" +
                "Project: " + project.getTitle() + "\n" +
                "Description: " + task.getDescription() + "\n" +
                "Status: " + task.getStatus() + "\n" +
                "Priority: " + task.getPriority() + "\n" +
                "Due Date: " + task.getDueDate() + "\n" +
                "Created: " + task.getCreatedDate();

        JOptionPane.showMessageDialog(this, details, "Task Details", JOptionPane.INFORMATION_MESSAGE);
    }

    private void updateProfile(String name, String email, String newPassword) {
        if (name.isEmpty() || email.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Name and email cannot be empty!");
            return;
        }

        currentUser.setName(name);
        currentUser.setEmail(email);
        if (!newPassword.isEmpty()) {
            currentUser.setPassword(newPassword);
        }

        if (userDAO.updateUser(currentUser)) {
            JOptionPane.showMessageDialog(this, "Profile updated successfully!");
        } else {
            JOptionPane.showMessageDialog(this, "Failed to update profile!");
        }
    }

    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        JMenu fileMenu = new JMenu("File");
        JMenuItem logoutItem = new JMenuItem("Logout");
        logoutItem.addActionListener(e -> logout());
        fileMenu.add(logoutItem);
        menuBar.add(fileMenu);
        setJMenuBar(menuBar);
    }

    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to logout?", "Confirm Logout", JOptionPane.YES_NO_OPTION);
        if (confirm == JOptionPane.YES_OPTION) {
            dispose();
            new LoginFrame();
        }
    }
}
