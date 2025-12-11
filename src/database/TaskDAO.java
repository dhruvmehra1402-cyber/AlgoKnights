package database;

import models.Task;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TaskDAO {
    private Connection connection;

    public TaskDAO() {
        this.connection = DatabaseConnection.getConnection();
    }

    public boolean createTask(Task task) {
        String sql = "INSERT INTO tasks (project_id, title, description, assigned_to, priority, status, due_date) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try {
            PreparedStatement pstmt = connection.prepareStatement(sql);
            pstmt.setInt(1, task.getProjectId());
            pstmt.setString(2, task.getTitle());
            pstmt.setString(3, task.getDescription());
            pstmt.setInt(4, task.getAssignedTo());
            pstmt.setString(5, task.getPriority());
            pstmt.setString(6, task.getStatus());
            pstmt.setTimestamp(7, task.getDueDate());
            pstmt.executeUpdate();
            pstmt.close();
            return true;
        } catch (SQLException e) {
            System.out.println("Error creating task: " + e.getMessage());
            return false;
        }
    }

    public Task getTaskById(int id) {
        String sql = "SELECT t.*, p.title as project_title, u.name as assigned_name FROM tasks t " +
                "LEFT JOIN projects p ON t.project_id = p.id " +
                "LEFT JOIN users u ON t.assigned_to = u.id WHERE t.id = ?";
        try {
            PreparedStatement pstmt = connection.prepareStatement(sql);
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                Task task = new Task(rs.getInt("id"), rs.getInt("project_id"), rs.getString("project_title"),
                        rs.getString("title"), rs.getString("description"), rs.getInt("assigned_to"),
                        rs.getString("assigned_name"), rs.getString("priority"), rs.getString("status"),
                        rs.getTimestamp("due_date"), rs.getTimestamp("created_date"));
                rs.close();
                pstmt.close();
                return task;
            }
            rs.close();
            pstmt.close();
        } catch (SQLException e) {
            System.out.println("Error getting task: " + e.getMessage());
        }
        return null;
    }

    public List<Task> getAllTasks() {
        List<Task> tasks = new ArrayList<>();
        String sql = "SELECT t.*, p.title as project_title, u.name as assigned_name FROM tasks t " +
                "LEFT JOIN projects p ON t.project_id = p.id " +
                "LEFT JOIN users u ON t.assigned_to = u.id";
        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                Task task = new Task(rs.getInt("id"), rs.getInt("project_id"), rs.getString("project_title"),
                        rs.getString("title"), rs.getString("description"), rs.getInt("assigned_to"),
                        rs.getString("assigned_name"), rs.getString("priority"), rs.getString("status"),
                        rs.getTimestamp("due_date"), rs.getTimestamp("created_date"));
                tasks.add(task);
            }
            rs.close();
            stmt.close();
        } catch (SQLException e) {
            System.out.println("Error getting tasks: " + e.getMessage());
        }
        return tasks;
    }

    public List<Task> getTasksByProject(int projectId) {
        List<Task> tasks = new ArrayList<>();
        String sql = "SELECT t.*, p.title as project_title, u.name as assigned_name FROM tasks t " +
                "LEFT JOIN projects p ON t.project_id = p.id " +
                "LEFT JOIN users u ON t.assigned_to = u.id WHERE t.project_id = ?";
        try {
            PreparedStatement pstmt = connection.prepareStatement(sql);
            pstmt.setInt(1, projectId);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                Task task = new Task(rs.getInt("id"), rs.getInt("project_id"), rs.getString("project_title"),
                        rs.getString("title"), rs.getString("description"), rs.getInt("assigned_to"),
                        rs.getString("assigned_name"), rs.getString("priority"), rs.getString("status"),
                        rs.getTimestamp("due_date"), rs.getTimestamp("created_date"));
                tasks.add(task);
            }
            rs.close();
            pstmt.close();
        } catch (SQLException e) {
            System.out.println("Error getting tasks by project: " + e.getMessage());
        }
        return tasks;
    }

    public List<Task> getTasksByUser(int userId) {
        List<Task> tasks = new ArrayList<>();
        String sql = "SELECT t.*, p.title as project_title, u.name as assigned_name FROM tasks t " +
                "LEFT JOIN projects p ON t.project_id = p.id " +
                "LEFT JOIN users u ON t.assigned_to = u.id WHERE t.assigned_to = ?";
        try {
            PreparedStatement pstmt = connection.prepareStatement(sql);
            pstmt.setInt(1, userId);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                Task task = new Task(rs.getInt("id"), rs.getInt("project_id"), rs.getString("project_title"),
                        rs.getString("title"), rs.getString("description"), rs.getInt("assigned_to"),
                        rs.getString("assigned_name"), rs.getString("priority"), rs.getString("status"),
                        rs.getTimestamp("due_date"), rs.getTimestamp("created_date"));
                tasks.add(task);
            }
            rs.close();
            pstmt.close();
        } catch (SQLException e) {
            System.out.println("Error getting tasks by user: " + e.getMessage());
        }
        return tasks;
    }

    public boolean updateTask(Task task) {
        String sql = "UPDATE tasks SET title = ?, description = ?, assigned_to = ?, priority = ?, status = ?, due_date = ? WHERE id = ?";
        try {
            PreparedStatement pstmt = connection.prepareStatement(sql);
            pstmt.setString(1, task.getTitle());
            pstmt.setString(2, task.getDescription());
            pstmt.setInt(3, task.getAssignedTo());
            pstmt.setString(4, task.getPriority());
            pstmt.setString(5, task.getStatus());
            pstmt.setTimestamp(6, task.getDueDate());
            pstmt.setInt(7, task.getId());
            pstmt.executeUpdate();
            pstmt.close();
            return true;
        } catch (SQLException e) {
            System.out.println("Error updating task: " + e.getMessage());
            return false;
        }
    }

    public boolean deleteTask(int id) {
        String sql = "DELETE FROM tasks WHERE id = ?";
        try {
            PreparedStatement pstmt = connection.prepareStatement(sql);
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
            pstmt.close();
            return true;
        } catch (SQLException e) {
            System.out.println("Error deleting task: " + e.getMessage());
            return false;
        }
    }
}
