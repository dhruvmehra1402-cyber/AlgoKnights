package database;

import java.sql.*;

public class DatabaseConnection {
    private static Connection connection = null;
    private static final String JDBC_URL = "jdbc:sqlite:projectmanagement.db";
    private static final String DRIVER = "org.sqlite.JDBC";

    public static void connect() {
        try {
            Class.forName(DRIVER);
            connection = DriverManager.getConnection(JDBC_URL);
            System.out.println("Database connected successfully!");
            createTables();
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Error connecting to database: " + e.getMessage());
        }
    }

    public static Connection getConnection() {
        if (connection == null) {
            connect();
        }
        return connection;
    }

    public static void createTables() {
        try {
            Statement statement = connection.createStatement();

            // Create Users Table
            String usersSQL = "CREATE TABLE IF NOT EXISTS users (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "name TEXT NOT NULL," +
                    "email TEXT UNIQUE NOT NULL," +
                    "password TEXT NOT NULL," +
                    "role TEXT NOT NULL," +
                    "created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP)";
            statement.execute(usersSQL);

            // Create Projects Table
            String projectsSQL = "CREATE TABLE IF NOT EXISTS projects (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "title TEXT NOT NULL," +
                    "description TEXT," +
                    "manager_id INTEGER NOT NULL," +
                    "start_date TIMESTAMP," +
                    "end_date TIMESTAMP," +
                    "status TEXT DEFAULT 'ACTIVE'," +
                    "created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP," +
                    "FOREIGN KEY(manager_id) REFERENCES users(id))";
            statement.execute(projectsSQL);

            // Create Tasks Table
            String tasksSQL = "CREATE TABLE IF NOT EXISTS tasks (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                    "project_id INTEGER NOT NULL," +
                    "title TEXT NOT NULL," +
                    "description TEXT," +
                    "assigned_to INTEGER," +
                    "priority TEXT," +
                    "status TEXT DEFAULT 'PENDING'," +
                    "due_date TIMESTAMP," +
                    "created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP," +
                    "FOREIGN KEY(project_id) REFERENCES projects(id)," +
                    "FOREIGN KEY(assigned_to) REFERENCES users(id))";
            statement.execute(tasksSQL);

            // Insert sample data if tables are empty
            insertSampleData();

            statement.close();
            System.out.println("Tables created/verified successfully!");
        } catch (SQLException e) {
            System.out.println("Error creating tables: " + e.getMessage());
        }
    }

    private static void insertSampleData() {
        try {
            // Check if sample data already exists
            Statement stmt = connection.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT COUNT(*) FROM users");
            rs.next();
            if (rs.getInt(1) > 0) {
                rs.close();
                stmt.close();
                return; // Sample data already exists
            }
            rs.close();
            stmt.close();

            // Insert Admin
            String adminSQL = "INSERT INTO users (name, email, password, role) VALUES (?, ?, ?, ?)";
            PreparedStatement pstmt = connection.prepareStatement(adminSQL);
            pstmt.setString(1, "Admin User");
            pstmt.setString(2, "admin@gmail.com");
            pstmt.setString(3, "admin123");
            pstmt.setString(4, "ADMIN");
            pstmt.executeUpdate();

            // Insert Project Manager
            pstmt = connection.prepareStatement(adminSQL);
            pstmt.setString(1, "John PM");
            pstmt.setString(2, "john@gmail.com");
            pstmt.setString(3, "john123");
            pstmt.setString(4, "PROJECT_MANAGER");
            pstmt.executeUpdate();

            // Insert Team Members
            pstmt = connection.prepareStatement(adminSQL);
            pstmt.setString(1, "Alice Member");
            pstmt.setString(2, "alice@gmail.com");
            pstmt.setString(3, "alice123");
            pstmt.setString(4, "TEAM_MEMBER");
            pstmt.executeUpdate();

            pstmt = connection.prepareStatement(adminSQL);
            pstmt.setString(1, "Bob Member");
            pstmt.setString(2, "bob@gmail.com");
            pstmt.setString(3, "bob123");
            pstmt.setString(4, "TEAM_MEMBER");
            pstmt.executeUpdate();

            pstmt = connection.prepareStatement(adminSQL);
            pstmt.setString(1, "Carol Member");
            pstmt.setString(2, "carol@gmail.com");
            pstmt.setString(3, "carol123");
            pstmt.setString(4, "TEAM_MEMBER");
            pstmt.executeUpdate();

            pstmt.close();
            System.out.println("Sample data inserted successfully!");
        } catch (SQLException e) {
            // Silent fail - sample data may already exist
        }
    }

    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("Database connection closed!");
            }
        } catch (SQLException e) {
            System.out.println("Error closing connection: " + e.getMessage());
        }
    }
}
