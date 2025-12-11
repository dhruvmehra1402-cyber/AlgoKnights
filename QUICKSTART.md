# Quick Start Guide

## Step 1: Download Dependencies

Download the SQLite JDBC driver from:
https://github.com/xerial/sqlite-jdbc/releases

Look for: `sqlite-jdbc-3.43.0.0.jar` (or latest version)

Create a `lib` folder in the project root and place the JAR file inside:
```
OnlineProjectManagementTool/
└── lib/
    └── sqlite-jdbc-3.43.0.0.jar
```

## Step 2: Compile the Project (Windows)

Open Command Prompt and navigate to the project directory:

```bash
cd OnlineProjectManagementTool
javac -d bin ^
    src\Main.java ^
    src\models\User.java ^
    src\models\Project.java ^
    src\models\Task.java ^
    src\database\DatabaseConnection.java ^
    src\database\UserDAO.java ^
    src\database\ProjectDAO.java ^
    src\database\TaskDAO.java ^
    src\gui\LoginFrame.java ^
    src\gui\SignupFrame.java ^
    src\gui\AdminDashboard.java ^
    src\gui\ProjectManagerDashboard.java ^
    src\gui\TeamMemberDashboard.java
```

Or use the provided batch script:
```bash
run.bat
```

## Step 3: Run the Application

```bash
java -cp "bin;lib\*" Main
```

## First Login

Use these test credentials:

### Admin Account
- **Email**: admin@gmail.com
- **Password**: admin123

### Project Manager
- **Email**: john@gmail.com
- **Password**: john123

### Team Members
- **Alice**: alice@gmail.com / alice123
- **Bob**: bob@gmail.com / bob123
- **Carol**: carol@gmail.com / carol123

## Troubleshooting

### Issue 1: "Class not found: org.sqlite.JDBC"
**Solution**: 
- Ensure sqlite-jdbc JAR is in the `lib` folder
- Check classpath includes the JAR file

### Issue 2: "Cannot find symbol"
**Solution**:
- Ensure all source files are in correct directories
- Verify `src` folder structure

### Issue 3: Database lock error
**Solution**:
- Delete `projectmanagement.db`
- Restart the application
- A new database will be created

## File Structure Verification

Before running, ensure this structure:
```
OnlineProjectManagementTool/
├── src/
│   ├── Main.java
│   ├── models/
│   │   ├── User.java
│   │   ├── Project.java
│   │   └── Task.java
│   ├── database/
│   │   ├── DatabaseConnection.java
│   │   ├── UserDAO.java
│   │   ├── ProjectDAO.java
│   │   └── TaskDAO.java
│   └── gui/
│       ├── LoginFrame.java
│       ├── SignupFrame.java
│       ├── AdminDashboard.java
│       ├── ProjectManagerDashboard.java
│       └── TeamMemberDashboard.java
├── lib/
│   └── sqlite-jdbc-3.43.0.0.jar
├── bin/ (created after compilation)
├── run.bat
├── run.sh
├── README.md
└── QUICKSTART.md
```

## Next Steps

1. **Login** with the test credentials
2. **Explore** each role's dashboard
3. **Create** test data (projects, tasks)
4. **Study** the code to understand the architecture
5. **Extend** the project with your own features

## Common Questions

**Q: Where is my data stored?**
A: In `projectmanagement.db` file created in the project root.

**Q: Can I delete and restart?**
A: Yes! Delete `projectmanagement.db` to reset the database.

**Q: How do I add new users?**
A: Click "Sign Up" on the login screen or use Admin dashboard.

**Q: Can I change user roles after creation?**
A: Yes! Use the Admin dashboard User Management tab.

For more detailed information, see **README.md**.
