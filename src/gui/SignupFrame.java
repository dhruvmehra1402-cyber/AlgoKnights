package gui;

import database.UserDAO;
import models.User;
import javax.swing.*;

public class SignupFrame extends JFrame {
    private JTextField nameField, emailField;
    private JPasswordField passwordField;
    private JComboBox<String> roleCombo;
    private UserDAO userDAO;

    public SignupFrame() {
        setTitle("Sign Up");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(400, 350);
        setLocationRelativeTo(null);
        setResizable(false);

        userDAO = new UserDAO();

        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel titleLabel = new JLabel("Create Account");
        titleLabel.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 18));
        titleLabel.setAlignmentX(java.awt.Component.CENTER_ALIGNMENT);
        mainPanel.add(titleLabel);
        mainPanel.add(Box.createVerticalStrut(20));

        // Name
        JPanel namePanel = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));
        namePanel.setMaximumSize(new java.awt.Dimension(360, 40));
        JLabel nameLabel = new JLabel("Name: ");
        nameLabel.setPreferredSize(new java.awt.Dimension(80, 25));
        nameField = new JTextField(20);
        namePanel.add(nameLabel);
        namePanel.add(nameField);
        mainPanel.add(namePanel);

        // Email
        JPanel emailPanel = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));
        emailPanel.setMaximumSize(new java.awt.Dimension(360, 40));
        JLabel emailLabel = new JLabel("Email: ");
        emailPanel.add(emailLabel);
        emailField = new JTextField(20);
        emailPanel.add(emailField);
        mainPanel.add(emailPanel);

        // Password
        JPanel passPanel = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));
        passPanel.setMaximumSize(new java.awt.Dimension(360, 40));
        JLabel passLabel = new JLabel("Password: ");
        passPanel.add(passLabel);
        passwordField = new JPasswordField(20);
        passPanel.add(passwordField);
        mainPanel.add(passPanel);

        // Role
        JPanel rolePanel = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.LEFT));
        rolePanel.setMaximumSize(new java.awt.Dimension(360, 40));
        JLabel roleLabel = new JLabel("Role: ");
        roleLabel.setPreferredSize(new java.awt.Dimension(80, 25));
        roleCombo = new JComboBox<>(new String[]{"TEAM_MEMBER", "PROJECT_MANAGER", "ADMIN"});
        roleCombo.setPreferredSize(new java.awt.Dimension(150, 25));
        rolePanel.add(roleLabel);
        rolePanel.add(roleCombo);
        mainPanel.add(rolePanel);

        mainPanel.add(Box.createVerticalStrut(20));

        JPanel buttonPanel = new JPanel(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER));
        buttonPanel.setMaximumSize(new java.awt.Dimension(360, 50));

        JButton signupBtn = new JButton("Sign Up");
        signupBtn.addActionListener(e -> signup());
        buttonPanel.add(signupBtn);

        JButton backBtn = new JButton("Back");
        backBtn.addActionListener(e -> {
            new LoginFrame();
            dispose();
        });
        buttonPanel.add(backBtn);

        mainPanel.add(buttonPanel);
        add(mainPanel);
        setVisible(true);
    }

    private void signup() {
        String name = nameField.getText();
        String email = emailField.getText();
        String password = new String(passwordField.getPassword());
        String role = (String) roleCombo.getSelectedItem();

        if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (userDAO.emailExists(email)) {
            JOptionPane.showMessageDialog(this, "Email already exists!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        User user = new User(name, email, password, role);
        if (userDAO.createUser(user)) {
            JOptionPane.showMessageDialog(this, "Account created successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
            new LoginFrame();
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Error creating account!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}
