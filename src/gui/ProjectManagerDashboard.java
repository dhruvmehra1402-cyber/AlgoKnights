package gui;

import database.ProjectDAO;
import database.TaskDAO;
import database.UserDAO;
import models.Project;
import models.Task;
import models.User;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.sql.Timestamp;
import java.util.List;

public class ProjectManagerDashboard extends JFrame {
    private User currentUser;
    private ProjectDAO projectDAO;
    private TaskDAO taskDAO;
    private UserDAO userDAO;
    private JTable projectsTable, tasksTable;
    private DefaultTableModel projectsTableModel, tasksTableModel;

    public ProjectManagerDashboard(User user) {
        this.currentUser = user;
        this.projectDAO = new ProjectDAO();
        this.taskDAO = new TaskDAO();
        this.userDAO = new UserDAO();

        setTitle("Project Manager Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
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
        tabbedPane.addTab("Projects", createProjectsTab());
        tabbedPane.addTab("Tasks", createTasksTab());
        tabbedPane.addTab("Progress", createProgressTab());
        tabbedPane.addTab("Team Members", createTeamTab());

        add(tabbedPane);
        setVisible(true);
    }

    private JPanel createProjectsTab() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        projectsTableModel = new DefaultTableModel(new String[]{"ID", "Title", "Status", "Start Date", "End Date"}, 0);
        projectsTable = new JTable(projectsTableModel);
        loadProjectsTable();

        JScrollPane scrollPane = new JScrollPane(projectsTable);
        panel.add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        JButton createBtn = new JButton("Create Project");
        createBtn.addActionListener(e -> createProject());
        JButton deleteBtn = new JButton("Delete Project");
        deleteBtn.addActionListener(e -> deleteProject());
        buttonPanel.add(createBtn);
        buttonPanel.add(deleteBtn);

        panel.add(buttonPanel, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel createTasksTab() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        tasksTableModel = new DefaultTableModel(new String[]{"ID", "Title", "Project", "Assigned To", "Priority", "Status"}, 0);
        tasksTable = new JTable(tasksTableModel);
        loadTasksTable();

        JScrollPane scrollPane = new JScrollPane(tasksTable);
        panel.add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        JButton createBtn = new JButton("Create Task");
        createBtn.addActionListener(e -> createTask());
        JButton updateBtn = new JButton("Update Task");
        updateBtn.addActionListener(e -> updateTask());
        JButton deleteBtn = new JButton("Delete Task");
        deleteBtn.addActionListener(e -> deleteTask());
        buttonPanel.add(createBtn);
        buttonPanel.add(updateBtn);
        buttonPanel.add(deleteBtn);

        panel.add(buttonPanel, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel createProgressTab() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        List<Project> projects = projectDAO.getProjectsByManager(currentUser.getId());
        for (Project project : projects) {
            List<Task> projectTasks = taskDAO.getTasksByProject(project.getId());
            long completedTasks = projectTasks.stream().filter(t -> "COMPLETED".equals(t.getStatus())).count();
            int progress = projectTasks.isEmpty() ? 0 : (int) (completedTasks * 100 / projectTasks.size());

            JPanel projectPanel = new JPanel(new BorderLayout());
            projectPanel.setBorder(BorderFactory.createTitledBorder(project.getTitle()));
            projectPanel.setMaximumSize(new Dimension(400, 80));

            JProgressBar progressBar = new JProgressBar(0, 100);
            progressBar.setValue(progress);
            progressBar.setString(progress + "%");
            progressBar.setStringPainted(true);

            projectPanel.add(new JLabel("Progress: " + completedTasks + "/" + projectTasks.size() + " tasks completed"), BorderLayout.NORTH);
            projectPanel.add(progressBar, BorderLayout.CENTER);

            panel.add(projectPanel);
            panel.add(Box.createVerticalStrut(10));
        }

        panel.add(Box.createVerticalGlue());
        JScrollPane scrollPane = new JScrollPane(panel);
        return new JPanel(new BorderLayout()) {{
            add(scrollPane, BorderLayout.CENTER);
        }};
    }

    private JPanel createTeamTab() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        List<User> teamMembers = userDAO.getUsersByRole("TEAM_MEMBER");
        for (User member : teamMembers) {
            List<Task> memberTasks = taskDAO.getTasksByUser(member.getId());
            long completedTasks = memberTasks.stream().filter(t -> "COMPLETED".equals(t.getStatus())).count();

            JLabel memberLabel = new JLabel(member.getName() + " - " + completedTasks + "/" + memberTasks.size() + " tasks completed");
            memberLabel.setFont(new Font("Arial", Font.PLAIN, 12));
            panel.add(memberLabel);
            panel.add(Box.createVerticalStrut(5));
        }

        panel.add(Box.createVerticalGlue());
        JScrollPane scrollPane2 = new JScrollPane(panel);
        return new JPanel(new BorderLayout()) {{
            add(scrollPane2, BorderLayout.CENTER);
        }};
    }

    private void loadProjectsTable() {
        projectsTableModel.setRowCount(0);
        List<Project> projects = projectDAO.getProjectsByManager(currentUser.getId());
        for (Project project : projects) {
            projectsTableModel.addRow(new Object[]{
                    project.getId(), project.getTitle(), project.getStatus(), project.getStartDate(), project.getEndDate()
            });
        }
    }

    private void loadTasksTable() {
        tasksTableModel.setRowCount(0);
        List<Project> projects = projectDAO.getProjectsByManager(currentUser.getId());
        for (Project project : projects) {
            List<Task> tasks = taskDAO.getTasksByProject(project.getId());
            for (Task task : tasks) {
                tasksTableModel.addRow(new Object[]{
                        task.getId(), task.getTitle(), task.getProjectTitle(), task.getAssignedToName(), task.getPriority(), task.getStatus()
                });
            }
        }
    }

    private void createProject() {
        JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
        JTextField titleField = new JTextField();
        JTextArea descField = new JTextArea(2, 20);
        JTextField startField = new JTextField();
        JTextField endField = new JTextField();

        panel.add(new JLabel("Title:"));
        panel.add(titleField);
        panel.add(new JLabel("Description:"));
        panel.add(new JScrollPane(descField));
        panel.add(new JLabel("Start Date (YYYY-MM-DD):"));
        panel.add(startField);
        panel.add(new JLabel("End Date (YYYY-MM-DD):"));
        panel.add(endField);

        int result = JOptionPane.showConfirmDialog(this, panel, "Create Project", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            try {
                Timestamp startDate = Timestamp.valueOf(startField.getText() + " 00:00:00");
                Timestamp endDate = Timestamp.valueOf(endField.getText() + " 00:00:00");
                Project project = new Project(titleField.getText(), descField.getText(), currentUser.getId(), startDate, endDate);
                if (projectDAO.createProject(project)) {
                    loadProjectsTable();
                    JOptionPane.showMessageDialog(this, "Project created successfully!");
                }
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: Invalid date format!");
            }
        }
    }

    private void deleteProject() {
        int selectedRow = projectsTable.getSelectedRow();
        if (selectedRow >= 0) {
            int projectId = (int) projectsTableModel.getValueAt(selectedRow, 0);
            if (projectDAO.deleteProject(projectId)) {
                loadProjectsTable();
                loadTasksTable();
                JOptionPane.showMessageDialog(this, "Project deleted!");
            }
        } else {
            JOptionPane.showMessageDialog(this, "Please select a project!");
        }
    }

    private void createTask() {
        List<Project> projects = projectDAO.getProjectsByManager(currentUser.getId());
        if (projects.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Create a project first!");
            return;
        }

        List<User> teamMembers = userDAO.getUsersByRole("TEAM_MEMBER");
        if (teamMembers.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No team members available!");
            return;
        }

        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        JComboBox<String> projectCombo = new JComboBox<>(projects.stream().map(Project::getTitle).toArray(String[]::new));
        JTextField titleField = new JTextField();
        JTextArea descField = new JTextArea(2, 20);
        JComboBox<String> memberCombo = new JComboBox<>(teamMembers.stream().map(User::getName).toArray(String[]::new));
        JComboBox<String> priorityCombo = new JComboBox<>(new String[]{"HIGH", "MEDIUM", "LOW"});

        panel.add(new JLabel("Project:"));
        panel.add(projectCombo);
        panel.add(new JLabel("Title:"));
        panel.add(titleField);
        panel.add(new JLabel("Description:"));
        panel.add(new JScrollPane(descField));
        panel.add(new JLabel("Assign To:"));
        panel.add(memberCombo);
        panel.add(new JLabel("Priority:"));
        panel.add(priorityCombo);

        int result = JOptionPane.showConfirmDialog(this, panel, "Create Task", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            Project selected = projects.get(projectCombo.getSelectedIndex());
            User assignedUser = teamMembers.get(memberCombo.getSelectedIndex());
            Task task = new Task(selected.getId(), titleField.getText(), descField.getText(), assignedUser.getId(), (String) priorityCombo.getSelectedItem());
            if (taskDAO.createTask(task)) {
                loadTasksTable();
                JOptionPane.showMessageDialog(this, "Task created!");
            }
        }
    }

    private void updateTask() {
        int selectedRow = tasksTable.getSelectedRow();
        if (selectedRow >= 0) {
            int taskId = (int) tasksTableModel.getValueAt(selectedRow, 0);
            Task task = taskDAO.getTaskById(taskId);
            
            JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
            JTextField titleField = new JTextField(task.getTitle());
            JComboBox<String> statusCombo = new JComboBox<>(new String[]{"PENDING", "IN_PROGRESS", "COMPLETED"});
            statusCombo.setSelectedItem(task.getStatus());
            JComboBox<String> priorityCombo = new JComboBox<>(new String[]{"HIGH", "MEDIUM", "LOW"});
            priorityCombo.setSelectedItem(task.getPriority());
            
            panel.add(new JLabel("Title:"));
            panel.add(titleField);
            panel.add(new JLabel("Status:"));
            panel.add(statusCombo);
            panel.add(new JLabel("Priority:"));
            panel.add(priorityCombo);
            
            int result = JOptionPane.showConfirmDialog(this, panel, "Update Task", JOptionPane.OK_CANCEL_OPTION);
            if (result == JOptionPane.OK_OPTION) {
                task.setTitle(titleField.getText());
                task.setStatus((String) statusCombo.getSelectedItem());
                task.setPriority((String) priorityCombo.getSelectedItem());
                if (taskDAO.updateTask(task)) {
                    loadTasksTable();
                    JOptionPane.showMessageDialog(this, "Task updated!");
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "Please select a task!");
        }
    }

    private void deleteTask() {
        int selectedRow = tasksTable.getSelectedRow();
        if (selectedRow >= 0) {
            int taskId = (int) tasksTableModel.getValueAt(selectedRow, 0);
            if (taskDAO.deleteTask(taskId)) {
                loadTasksTable();
                JOptionPane.showMessageDialog(this, "Task deleted!");
            }
        } else {
            JOptionPane.showMessageDialog(this, "Please select a task!");
        }
    }

    private void logout() {
        new LoginFrame();
        dispose();
    }
}
