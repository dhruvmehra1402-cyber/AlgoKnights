# Code Architecture & Design Patterns

## Project Architecture

This project follows a simplified **Model-View-Controller (MVC)** pattern:

```
┌─────────────────────────────────────┐
│         GUI Layer (View)             │
│  LoginFrame, Dashboards, Dialogs    │
└──────────────┬──────────────────────┘
               │
┌──────────────▼──────────────────────┐
│      DAO Layer (Model)              │
│  UserDAO, ProjectDAO, TaskDAO       │
└──────────────┬──────────────────────┘
               │
┌──────────────▼──────────────────────┐
│    Data Layer (Database)            │
│    SQLite via JDBC                  │
└─────────────────────────────────────┘
```

## Design Patterns Used

### 1. **DAO (Data Access Object) Pattern**
- **Location**: `database/` package
- **Purpose**: Isolate database operations from business logic
- **Classes**: `UserDAO`, `ProjectDAO`, `TaskDAO`

```java
// Example: UserDAO abstracts database operations
UserDAO userDAO = new UserDAO();
List<User> users = userDAO.getAllUsers();
boolean success = userDAO.createUser(newUser);
```

### 2. **Singleton Pattern** (Modified)
- **Location**: `DatabaseConnection`
- **Purpose**: Ensure single database connection
- **Implementation**: Static methods for connection management

```java
Connection conn = DatabaseConnection.getConnection();
```

### 3. **MVC Pattern**
- **Model**: `models/` (User, Project, Task classes)
- **View**: `gui/` (Swing components)
- **Controller**: `DAO` classes handle business logic

## Package Organization

### `models/` Package
Contains data models representing database entities:
- **User.java**: User entity with POJO pattern
- **Project.java**: Project entity
- **Task.java**: Task entity

**Key Principle**: Models are simple data containers with getters/setters.

### `database/` Package
Handles all database operations:

- **DatabaseConnection.java**
  - Manages SQLite connection
  - Creates tables on initialization
  - Provides static connection access

- **UserDAO.java**
  - CRUD operations for users
  - Authentication logic
  - Role-based queries

- **ProjectDAO.java**
  - Project management operations
  - Query by manager
  - Status updates

- **TaskDAO.java**
  - Task assignment and tracking
  - Status updates
  - Query by project or assignee

### `gui/` Package
All Swing-based user interfaces:

- **LoginFrame.java**
  - Entry point
  - Authentication form
  - User registration

- **SignupFrame.java**
  - Registration dialog
  - Email validation
  - Role assignment

- **AdminDashboard.java**
  - User management
  - System overview
  - Performance metrics

- **ProjectManagerDashboard.java**
  - Project creation
  - Task assignment
  - Progress tracking

- **TeamMemberDashboard.java**
  - Task viewing
  - Status updates
  - Profile management

## Class Relationships

```
┌─────────────────┐
│      User       │
├─────────────────┤
│ - id: int       │
│ - name: String  │
│ - email: String │
│ - role: String  │
└────────┬────────┘
         │ manages
         │
┌────────▼─────────┐      ┌──────────────┐
│    Project       │      │  ProjectDAO  │
├──────────────────┤      ├──────────────┤
│ - id: int        │◄─────┤ + CRUD ops   │
│ - title: String  │      │ + queries    │
│ - managerId: int │      └──────────────┘
└────────┬─────────┘
         │ contains
         │
┌────────▼─────────┐      ┌──────────────┐
│      Task        │      │   TaskDAO    │
├──────────────────┤      ├──────────────┤
│ - id: int        │◄─────┤ + CRUD ops   │
│ - projectId: int │      │ + queries    │
│ - assignedTo: int│      └──────────────┘
└──────────────────┘
```

## Data Flow Example

### Creating a New Task (Project Manager Flow)

```
1. User clicks "Assign Task" button
   ↓
2. ProjectManagerDashboard.showAssignTaskDialog()
   ↓
3. Dialog collects: title, description, assignee, priority, due date
   ↓
4. New Task object created: Task(projectId, title, description, ...)
   ↓
5. TaskDAO.createTask(task) → SQL INSERT
   ↓
6. Database stores the task
   ↓
7. Table refreshed: loadTasksTable()
   ↓
8. UI updates with new task
```

### Authenticating User (Login Flow)

```
1. User enters email & password
   ↓
2. LoginFrame calls UserDAO.authenticateUser(email, password)
   ↓
3. DAO executes: SELECT * FROM users WHERE email=? AND password=?
   ↓
4. If found: Returns User object
   If not found: Returns null
   ↓
5. LoginFrame.openDashboard(user) called based on user.getRole()
   ↓
6. Appropriate dashboard opens (Admin/PM/TM)
```

## Key Design Decisions

### 1. **Plain Text Passwords**
```java
// Current (for learning):
user.setPassword("plainPassword");

// Production should use:
// user.setPassword(BCrypt.hashpw(password, BCrypt.gensalt()));
```

### 2. **JDBC vs ORM**
- **Why JDBC?**: Beginners understand SQL and connection management
- **Future**: Could migrate to JPA/Hibernate for larger projects

### 3. **No Transaction Management**
- Each DAO method auto-commits
- For production: Implement explicit transactions

### 4. **Simple Validation**
- Null/empty checks in GUI
- Email uniqueness checked before insert
- No complex validation rules

### 5. **Static Database Access**
```java
// All DAOs get connection via:
Connection conn = DatabaseConnection.getConnection();

// Instead of dependency injection (keeps code simple)
```

## Error Handling Strategy

### Try-Catch Pattern in DAOs
```java
public User getUserById(int id) {
    try {
        // Database operation
        PreparedStatement pstmt = connection.prepareStatement(sql);
        // Execute
        return user;
    } catch (SQLException e) {
        System.out.println("Error: " + e.getMessage());
        return null; // or throw exception
    }
}
```

### GUI Error Handling
```java
if (result == null) {
    JOptionPane.showMessageDialog(this, "Operation failed!", 
                                  "Error", JOptionPane.ERROR_MESSAGE);
}
```

## Concurrency Considerations

- **Current**: Not thread-safe (single user desktop app)
- **For multiple users**: 
  - Add synchronization to DAO methods
  - Use connection pooling
  - Implement locking mechanisms

## Performance Notes

### Database Queries
- All queries use `PreparedStatement` to prevent SQL injection
- Indexes on foreign keys and unique fields

### GUI Updates
- Table models cleared and repopulated (not optimal but simple)
- For large datasets: Implement pagination or lazy loading

### Memory Usage
- Reasonable for small to medium projects
- Loading all users/projects into memory acceptable for <1000 records

## Security Considerations

### Current Limitations
- ✗ Passwords stored in plain text
- ✗ No encryption for data in transit
- ✗ No session management

### Recommended Improvements
- ✓ Use BCrypt for password hashing
- ✓ Add SSL/TLS for network data
- ✓ Implement session timeouts
- ✓ Add role-based access control (RBAC) checks
- ✓ Validate all user inputs

## Testing Strategy

### Unit Testing (not implemented)
```java
// Example for future implementation:
public class UserDAOTest {
    @Test
    public void testCreateUser() {
        User user = new User("Test", "test@test.com", "pass", "TEAM_MEMBER");
        assertTrue(userDAO.createUser(user));
    }
}
```

### Manual Testing Checklist
- [ ] Login with valid credentials
- [ ] Login with invalid credentials
- [ ] Create new user
- [ ] Create project as PM
- [ ] Assign task as PM
- [ ] Update task status as TM
- [ ] Admin can delete users
- [ ] Admin can delete projects

## Future Enhancements

### Code Level
1. Add logging framework (Log4j)
2. Add unit tests (JUnit)
3. Implement proper exception hierarchy
4. Add dependency injection (Spring)
5. Implement design patterns more formally

### Feature Level
1. Add project templates
2. Add recurring tasks
3. Add time tracking
4. Add notifications
5. Add reporting module

### Architecture Level
1. Migrate to Spring Framework
2. Use Hibernate for ORM
3. Implement REST API
4. Add Angular/React frontend
5. Deploy to cloud

---

For code walkthroughs and detailed explanations, see individual file comments.
