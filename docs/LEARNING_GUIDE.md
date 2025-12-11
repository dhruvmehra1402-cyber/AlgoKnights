# Code Examples & Learning Guide

## 1. Understanding the Database Layer

### Example 1: Creating a New User

**Concept**: Using prepared statements to insert data safely

```java
// File: database/UserDAO.java
public boolean createUser(User user) {
    // SQL query with placeholders (?) for security
    String sql = "INSERT INTO users (name, email, password, role) VALUES (?, ?, ?, ?)";
    
    try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
        // Set values for each placeholder
        pstmt.setString(1, user.getName());      // ? index 1
        pstmt.setString(2, user.getEmail());     // ? index 2
        pstmt.setString(3, user.getPassword());  // ? index 3
        pstmt.setString(4, user.getRole());      // ? index 4
        
        // Execute the insert
        pstmt.executeUpdate();
        return true;
    } catch (SQLException e) {
        System.out.println("Error creating user: " + e.getMessage());
        return false;
    }
}
```

**What You Learn**:
- PreparedStatement prevents SQL injection
- Try-with-resources automatically closes resources
- Different parameter types (setString, setInt, etc.)
- Exception handling with SQLExceptions

---

### Example 2: Retrieving Data with ResultSet

**Concept**: Converting database rows into Java objects

```java
// File: database/UserDAO.java
public User getUserById(int id) {
    String sql = "SELECT * FROM users WHERE id = ?";
    
    try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
        pstmt.setInt(1, id);  // Set the ID parameter
        
        // executeQuery() returns ResultSet (table of results)
        ResultSet rs = pstmt.executeQuery();
        
        // rs.next() moves cursor to next row and returns true if exists
        if (rs.next()) {
            // Extract column values from current row
            return new User(
                rs.getInt("id"),           // Get integer column
                rs.getString("name"),      // Get string column
                rs.getString("email"),
                rs.getString("password"),
                rs.getString("role"),
                rs.getString("created_date")
            );
        }
    } catch (SQLException e) {
        System.out.println("Error getting user: " + e.getMessage());
    }
    return null;  // Return null if user not found
}
```

**What You Learn**:
- ResultSet iteration with rs.next()
- Type conversion (getInt, getString, etc.)
- NULL handling in database results
- Closing resources properly

---

### Example 3: Retrieving Multiple Records

**Concept**: Using while loop to process multiple rows

```java
// File: database/UserDAO.java
public List<User> getAllUsers() {
    List<User> users = new ArrayList<>();  // Container for results
    String sql = "SELECT * FROM users ORDER BY id DESC";
    
    try (Statement stmt = connection.createStatement()) {
        ResultSet rs = stmt.executeQuery(sql);
        
        // Loop through all rows in result
        while (rs.next()) {
            // Create User object for each row
            User user = new User(
                rs.getInt("id"),
                rs.getString("name"),
                rs.getString("email"),
                rs.getString("password"),
                rs.getString("role"),
                rs.getString("created_date")
            );
            users.add(user);  // Add to list
        }
    } catch (SQLException e) {
        System.out.println("Error getting all users: " + e.getMessage());
    }
    return users;
}
```

**What You Learn**:
- ArrayList for dynamic collections
- while loop for processing multiple rows
- Difference between Statement and PreparedStatement
- Building lists of objects from database data

---

## 2. Understanding the GUI Layer

### Example 4: Creating a Simple Table in Swing

**Concept**: Displaying database data in JTable

```java
// File: gui/AdminDashboard.java
private JPanel createUserManagementPanel() {
    JPanel panel = new JPanel(new BorderLayout());
    
    // Create table model with column headers
    DefaultTableModel tableModel = new DefaultTableModel(
        new String[]{"ID", "Name", "Email", "Role", "Created Date"}, 
        0  // 0 rows initially
    );
    
    JTable table = new JTable(tableModel);
    JScrollPane scrollPane = new JScrollPane(table);
    
    // Load data from database
    List<User> users = userDAO.getAllUsers();
    for (User user : users) {
        // Add each user as a row
        tableModel.addRow(new Object[]{
            user.getId(),
            user.getName(),
            user.getEmail(),
            user.getRole(),
            user.getCreatedDate()
        });
    }
    
    panel.add(scrollPane, BorderLayout.CENTER);
    return panel;
}
```

**What You Learn**:
- DefaultTableModel for dynamic table data
- Adding rows programmatically
- BorderLayout for panel organization
- JScrollPane for scrollable content

---

### Example 5: Handling Button Clicks

**Concept**: Event handling with ActionListener

```java
// File: gui/AdminDashboard.java
JButton addButton = new JButton("Add User");

// Anonymous inner class implementing ActionListener
addButton.addActionListener(new ActionListener() {
    @Override
    public void actionPerformed(ActionEvent e) {
        // This code runs when button is clicked
        showAddUserDialog();
    }
});

// Or using Lambda (Java 8+):
addButton.addActionListener(e -> showAddUserDialog());
```

**What You Learn**:
- Event-driven programming
- Anonymous inner classes
- Lambda expressions (modern approach)
- ActionListener interface

---

### Example 6: Creating a Dialog for User Input

**Concept**: Collecting data from user with JOptionPane

```java
// File: gui/AdminDashboard.java
private void showAddUserDialog() {
    // Create input fields
    JTextField nameField = new JTextField();
    JTextField emailField = new JTextField();
    JPasswordField passwordField = new JPasswordField();
    JComboBox<String> roleCombo = new JComboBox<>(
        new String[]{"TEAM_MEMBER", "PROJECT_MANAGER", "ADMIN"}
    );
    
    // Create panel with grid layout
    JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
    panel.add(new JLabel("Name:"));
    panel.add(nameField);
    panel.add(new JLabel("Email:"));
    panel.add(emailField);
    panel.add(new JLabel("Password:"));
    panel.add(passwordField);
    panel.add(new JLabel("Role:"));
    panel.add(roleCombo);
    
    // Show dialog and get result
    int result = JOptionPane.showConfirmDialog(
        this,           // Parent window
        panel,          // Content to show
        "Add New User", // Title
        JOptionPane.OK_CANCEL_OPTION
    );
    
    if (result == JOptionPane.OK_OPTION) {
        // User clicked OK button
        String name = nameField.getText();
        String email = emailField.getText();
        String password = new String(passwordField.getPassword());
        String role = (String) roleCombo.getSelectedItem();
        
        // Create and save user
        User newUser = new User(name, email, password, role);
        userDAO.createUser(newUser);
    }
    // If CANCEL, dialog simply closes
}
```

**What You Learn**:
- JTextField, JPasswordField, JComboBox components
- GridLayout for organizing components
- JOptionPane for dialogs
- Event-driven data collection
- ActionListener and event handling

---

## 3. Understanding Models (POJO)

### Example 7: Creating a Model Class

**Concept**: Simple data containers (Plain Old Java Objects)

```java
// File: models/User.java
public class User {
    // Private fields (data hiding - encapsulation)
    private int id;
    private String name;
    private String email;
    private String password;
    private String role;
    private String createdDate;
    
    // Default constructor
    public User() {
    }
    
    // Constructor with required fields
    public User(String name, String email, String password, String role) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
    }
    
    // Full constructor with all fields
    public User(int id, String name, String email, String password, 
                String role, String createdDate) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
        this.createdDate = createdDate;
    }
    
    // Getter methods (read data)
    public int getId() {
        return id;
    }
    
    public String getName() {
        return name;
    }
    
    // Setter methods (modify data)
    public void setName(String name) {
        this.name = name;
    }
    
    public void setEmail(String email) {
        this.email = email;
    }
    
    // toString for debugging
    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", role='" + role + '\'' +
                '}';
    }
}
```

**What You Learn**:
- Encapsulation: private fields with public getters/setters
- Constructor overloading (multiple constructors with different parameters)
- POJO pattern (simple data objects)
- toString() for debugging

---

## 4. Complete Workflow Examples

### Example 8: Creating a Project (Project Manager Workflow)

```java
// File: gui/ProjectManagerDashboard.java
private void showCreateProjectDialog() {
    // Step 1: Create input fields
    JTextField titleField = new JTextField();
    JTextArea descriptionArea = new JTextArea(4, 20);
    JTextField startDateField = new JTextField();
    JTextField endDateField = new JTextField();
    
    // Step 2: Create dialog
    JPanel panel = new JPanel(new GridLayout(4, 2, 10, 10));
    panel.add(new JLabel("Title:"));
    panel.add(titleField);
    panel.add(new JLabel("Description:"));
    panel.add(new JScrollPane(descriptionArea));
    panel.add(new JLabel("Start Date (YYYY-MM-DD):"));
    panel.add(startDateField);
    panel.add(new JLabel("End Date (YYYY-MM-DD):"));
    panel.add(endDateField);
    
    // Step 3: Show dialog
    int result = JOptionPane.showConfirmDialog(
        this, panel, "Create New Project", JOptionPane.OK_CANCEL_OPTION
    );
    
    // Step 4: Process result
    if (result == JOptionPane.OK_OPTION) {
        // Collect input
        String title = titleField.getText();
        String description = descriptionArea.getText();
        String startDate = startDateField.getText();
        String endDate = endDateField.getText();
        
        // Validate input
        if (!title.isEmpty() && !startDate.isEmpty() && !endDate.isEmpty()) {
            // Create Project object
            Project newProject = new Project(
                title, 
                description, 
                currentUser.getId(),  // Current user is the manager
                startDate, 
                endDate
            );
            
            // Save to database
            if (projectDAO.createProject(newProject)) {
                JOptionPane.showMessageDialog(this, "Project created successfully!");
                loadProjectsTable();  // Refresh table
            } else {
                JOptionPane.showMessageDialog(this, "Failed to create project!");
            }
        }
    }
}
```

**What You Learn**:
- End-to-end workflow from UI to database
- Input validation
- Object creation
- Database persistence
- UI refresh after changes

---

### Example 9: Updating Task Status (Team Member Workflow)

```java
// File: gui/TeamMemberDashboard.java
private void showUpdateTaskStatusDialog() {
    // Step 1: Get selected task from table
    int selectedRow = tasksTable.getSelectedRow();
    if (selectedRow == -1) {
        JOptionPane.showMessageDialog(this, "Please select a task!");
        return;
    }
    
    // Step 2: Retrieve task ID from table
    int taskId = (int) tasksTableModel.getValueAt(selectedRow, 0);
    
    // Step 3: Get task details from database
    Task task = taskDAO.getTaskById(taskId);
    
    // Step 4: Create dropdown with status options
    JComboBox<String> statusCombo = new JComboBox<>(
        new String[]{"PENDING", "IN_PROGRESS", "COMPLETED"}
    );
    statusCombo.setSelectedItem(task.getStatus());  // Set current status
    
    // Step 5: Show dialog
    JPanel panel = new JPanel(new GridLayout(1, 2, 10, 10));
    panel.add(new JLabel("Update Status:"));
    panel.add(statusCombo);
    
    int result = JOptionPane.showConfirmDialog(
        this, panel, "Update Task Status", JOptionPane.OK_CANCEL_OPTION
    );
    
    // Step 6: Process result
    if (result == JOptionPane.OK_OPTION) {
        // Update task object
        task.setStatus((String) statusCombo.getSelectedItem());
        
        // Save changes to database
        if (taskDAO.updateTask(task)) {
            JOptionPane.showMessageDialog(this, "Task status updated!");
            loadTasksTable();  // Refresh to show updated status
        }
    }
}
```

**What You Learn**:
- Table row selection
- Retrieving data from tables
- Updating database records
- Refreshing UI after updates

---

## 5. Common Patterns to Know

### Pattern 1: Null Checking
```java
// Safe way to handle nullable values
if (user != null && user.getRole() != null) {
    String role = user.getRole();
    // Use role safely
}
```

### Pattern 2: Empty String Checking
```java
// Check if string is empty
if (nameField.getText().isEmpty()) {
    JOptionPane.showMessageDialog(this, "Name cannot be empty!");
    return;
}

// Or using trim to remove spaces
if (nameField.getText().trim().isEmpty()) {
    // Field only contains spaces
}
```

### Pattern 3: Try-Catch-Finally
```java
try {
    // Code that might throw exception
    User user = userDAO.getUserById(1);
} catch (Exception e) {
    // Handle error
    System.out.println("Error: " + e.getMessage());
} finally {
    // Always executes, even if exception occurs
    // Use for cleanup (closing resources)
}
```

### Pattern 4: For-Each Loop
```java
// Iterating through list
List<User> users = userDAO.getAllUsers();
for (User user : users) {
    System.out.println(user.getName());
    // Add to table, etc.
}
```

---

## 6. Debugging Tips

### Enable Debug Output
```java
// In DatabaseConnection.java, queries are printed:
System.out.println("Executing: " + sql);
```

### Check Database Directly
```bash
# Use SQLite CLI to inspect database
sqlite3 projectmanagement.db
sqlite> SELECT * FROM users;
sqlite> SELECT COUNT(*) FROM projects;
```

### Add Print Statements
```java
// Before saving
System.out.println("About to save user: " + newUser);
System.out.println("User email: " + newUser.getEmail());

// After operation
if (userDAO.createUser(newUser)) {
    System.out.println("User created successfully!");
} else {
    System.out.println("Failed to create user!");
}
```

---

## 7. Exercises for Learning

### Exercise 1: Add New Field to User
1. Add "phone" field to User class
2. Add column to database schema
3. Update UserDAO methods
4. Add phone field to signup form

### Exercise 2: Add Task Comments
1. Create Comment model
2. Create comments table in database
3. Add CommentDAO
4. Display comments in task details

### Exercise 3: Add Search Functionality
1. Add search field to user management
2. Implement search in UserDAO
3. Filter table by search term

---

For more examples, check individual file comments in the source code!
