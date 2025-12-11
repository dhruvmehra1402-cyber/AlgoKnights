import gui.LoginFrame;
import database.DatabaseConnection;

/**
 * Main Application Entry Point
 * Online Project Management Tool
 * 
 * This is the entry point for the application.
 * It initializes the database and opens the login window.
 */
public class Main {
    public static void main(String[] args) {
        // Initialize database connection
        DatabaseConnection.connect();
        
        // Launch GUI
        javax.swing.SwingUtilities.invokeLater(() -> new LoginFrame());
    }
}
