@echo off
REM Compilation and Run Script for Online Project Management Tool
REM This script compiles and runs the application on Windows

setlocal enabledelayedexpansion

REM Create bin directory if it doesn't exist
if not exist "bin" mkdir bin

REM Compile all Java files
echo Compiling Java files...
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

if !errorlevel! neq 0 (
    echo Compilation failed!
    exit /b 1
)

echo Compilation successful!

REM Run the application
echo Starting application...
java -cp "bin;lib\*" Main

pause
