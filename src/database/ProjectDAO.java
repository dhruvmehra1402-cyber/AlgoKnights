package database;

import models.Project;
import models.User;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProjectDAO {
    private Connection connection;

    public ProjectDAO() {
        this.connection = DatabaseConnection.getConnection();
    }

    public boolean createProject(Project project) {
        String sql = "INSERT INTO projects (title, description, manager_id, start_date, end_date, status) VALUES (?, ?, ?, ?, ?, ?)";
        try {
            PreparedStatement pstmt = connection.prepareStatement(sql);
            pstmt.setString(1, project.getTitle());
            pstmt.setString(2, project.getDescription());
            pstmt.setInt(3, project.getManagerId());
            pstmt.setTimestamp(4, project.getStartDate());
            pstmt.setTimestamp(5, project.getEndDate());
            pstmt.setString(6, project.getStatus());
            pstmt.executeUpdate();
            pstmt.close();
            return true;
        } catch (SQLException e) {
            System.out.println("Error creating project: " + e.getMessage());
            return false;
        }
    }

    public Project getProjectById(int id) {
        String sql = "SELECT p.*, u.name FROM projects p LEFT JOIN users u ON p.manager_id = u.id WHERE p.id = ?";
        try {
            PreparedStatement pstmt = connection.prepareStatement(sql);
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            if (rs.next()) {
                Project project = new Project(rs.getInt("id"), rs.getString("title"), rs.getString("description"),
                        rs.getInt("manager_id"), rs.getString("name"), rs.getTimestamp("start_date"),
                        rs.getTimestamp("end_date"), rs.getString("status"), rs.getTimestamp("created_date"));
                rs.close();
                pstmt.close();
                return project;
            }
            rs.close();
            pstmt.close();
        } catch (SQLException e) {
            System.out.println("Error getting project: " + e.getMessage());
        }
        return null;
    }

    public List<Project> getAllProjects() {
        List<Project> projects = new ArrayList<>();
        String sql = "SELECT p.*, u.name FROM projects p LEFT JOIN users u ON p.manager_id = u.id";
        try {
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery(sql);
            while (rs.next()) {
                Project project = new Project(rs.getInt("id"), rs.getString("title"), rs.getString("description"),
                        rs.getInt("manager_id"), rs.getString("name"), rs.getTimestamp("start_date"),
                        rs.getTimestamp("end_date"), rs.getString("status"), rs.getTimestamp("created_date"));
                projects.add(project);
            }
            rs.close();
            stmt.close();
        } catch (SQLException e) {
            System.out.println("Error getting projects: " + e.getMessage());
        }
        return projects;
    }

    public List<Project> getProjectsByManager(int managerId) {
        List<Project> projects = new ArrayList<>();
        String sql = "SELECT p.*, u.name FROM projects p LEFT JOIN users u ON p.manager_id = u.id WHERE p.manager_id = ?";
        try {
            PreparedStatement pstmt = connection.prepareStatement(sql);
            pstmt.setInt(1, managerId);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                Project project = new Project(rs.getInt("id"), rs.getString("title"), rs.getString("description"),
                        rs.getInt("manager_id"), rs.getString("name"), rs.getTimestamp("start_date"),
                        rs.getTimestamp("end_date"), rs.getString("status"), rs.getTimestamp("created_date"));
                projects.add(project);
            }
            rs.close();
            pstmt.close();
        } catch (SQLException e) {
            System.out.println("Error getting projects by manager: " + e.getMessage());
        }
        return projects;
    }

    public boolean updateProject(Project project) {
        String sql = "UPDATE projects SET title = ?, description = ?, status = ?, start_date = ?, end_date = ? WHERE id = ?";
        try {
            PreparedStatement pstmt = connection.prepareStatement(sql);
            pstmt.setString(1, project.getTitle());
            pstmt.setString(2, project.getDescription());
            pstmt.setString(3, project.getStatus());
            pstmt.setTimestamp(4, project.getStartDate());
            pstmt.setTimestamp(5, project.getEndDate());
            pstmt.setInt(6, project.getId());
            pstmt.executeUpdate();
            pstmt.close();
            return true;
        } catch (SQLException e) {
            System.out.println("Error updating project: " + e.getMessage());
            return false;
        }
    }

    public boolean deleteProject(int id) {
        String sql = "DELETE FROM projects WHERE id = ?";
        try {
            PreparedStatement pstmt = connection.prepareStatement(sql);
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
            pstmt.close();
            return true;
        } catch (SQLException e) {
            System.out.println("Error deleting project: " + e.getMessage());
            return false;
        }
    }
}
