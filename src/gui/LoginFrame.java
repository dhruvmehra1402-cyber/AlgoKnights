package gui;

import database.UserDAO;
import models.User;
import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {
    public static User currentUser = null;
    private JTextField emailField;
    private JPasswordField passwordField;
    private UserDAO userDAO;

    public LoginFrame() {
        setTitle("Project Management Tool - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(400, 300);
        setLocationRelativeTo(null);
        setResizable(false);

        userDAO = new UserDAO();

        // Main Panel
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Title
        JLabel titleLabel = new JLabel("Project Management Tool");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainPanel.add(titleLabel);
        mainPanel.add(Box.createVerticalStrut(20));

        // Email
        JPanel emailPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        emailPanel.setMaximumSize(new Dimension(360, 40));
        JLabel emailLabel = new JLabel("Email: ");
        emailLabel.setPreferredSize(new Dimension(80, 25));
        emailField = new JTextField(20);
        emailPanel.add(emailLabel);
        emailPanel.add(emailField);
        mainPanel.add(emailPanel);

        // Password
        JPanel passPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        passPanel.setMaximumSize(new Dimension(360, 40));
        JLabel passLabel = new JLabel("Password: ");
        passPanel.add(passLabel);
        passwordField = new JPasswordField(20);
        passPanel.add(passwordField);
        mainPanel.add(passPanel);

        mainPanel.add(Box.createVerticalStrut(20));

        // Buttons
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttonPanel.setMaximumSize(new Dimension(360, 50));

        JButton loginBtn = new JButton("Login");
        loginBtn.addActionListener(e -> login());
        buttonPanel.add(loginBtn);

        JButton signupBtn = new JButton("Sign Up");
        signupBtn.addActionListener(e -> openSignup());
        buttonPanel.add(signupBtn);

        mainPanel.add(buttonPanel);

        add(mainPanel);
        setVisible(true);
    }

    private void login() {
        String email = emailField.getText();
        String password = new String(passwordField.getPassword());

        if (email.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter email and password!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        User user = userDAO.authenticateUser(email, password);
        if (user != null) {
            currentUser = user;
            openDashboard(user);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Invalid email or password!", "Login Failed", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void openDashboard(User user) {
        if ("ADMIN".equals(user.getRole())) {
            new AdminDashboard(user);
        } else if ("PROJECT_MANAGER".equals(user.getRole())) {
            new ProjectManagerDashboard(user);
        } else if ("TEAM_MEMBER".equals(user.getRole())) {
            new TeamMemberDashboard(user);
        }
    }

    private void openSignup() {
        new SignupFrame();
        dispose();
    }
}
