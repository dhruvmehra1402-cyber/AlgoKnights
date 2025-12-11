#!/bin/bash
# Compilation and Run Script for Online Project Management Tool
# This script compiles and runs the application on Linux/Mac

# Create bin directory if it doesn't exist
mkdir -p bin

# Compile all Java files
echo "Compiling Java files..."
javac -d bin \
    src/Main.java \
    src/models/User.java \
    src/models/Project.java \
    src/models/Task.java \
    src/database/DatabaseConnection.java \
    src/database/UserDAO.java \
    src/database/ProjectDAO.java \
    src/database/TaskDAO.java \
    src/gui/LoginFrame.java \
    src/gui/SignupFrame.java \
    src/gui/AdminDashboard.java \
    src/gui/ProjectManagerDashboard.java \
    src/gui/TeamMemberDashboard.java

if [ $? -ne 0 ]; then
    echo "Compilation failed!"
    exit 1
fi

echo "Compilation successful!"

# Run the application
echo "Starting application..."
java -cp "bin:lib/*" Main
