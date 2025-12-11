# 📊 Online Project Management Tool

[![Java](https://img.shields.io/badge/Java-8%2B-orange.svg)](https://www.oracle.com/java/)
[![SQLite](https://img.shields.io/badge/SQLite-3.43.0-blue.svg)](https://www.sqlite.org/)
[![License](https://img.shields.io/badge/License-MIT-green.svg)](LICENSE)
![Version](https://img.shields.io/badge/version-1.0.0-blue)

A **full-featured project management desktop application** built with **Java Swing** and **SQLite**. Perfect for learning Java GUI development, database integration, and software architecture patterns.

---

## ✨ Features

### 👨‍💼 Admin Dashboard
- ✅ User management (Create, Edit, Delete)
- ✅ Project oversight and monitoring
- ✅ System settings configuration
- ✅ Performance metrics and analytics

### 👔 Project Manager Dashboard
- ✅ Create and manage projects
- ✅ Assign tasks to team members
- ✅ Monitor project progress with visual indicators
- ✅ Track team member performance

### 👨‍💻 Team Member Dashboard
- ✅ View assigned tasks
- ✅ Update task status (Pending → In Progress → Completed)
- ✅ View project details
- ✅ Manage personal profile

---

## 🚀 Quick Start

### Prerequisites
- Java JDK 8 or higher
- SQLite JDBC Driver

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/YOUR_USERNAME/OnlineProjectManagementTool.git
   cd OnlineProjectManagementTool
   ```

2. **Download SQLite JDBC Driver**
   ```bash
   mkdir lib
   # Download from: https://repo1.maven.org/maven2/org/xerial/sqlite-jdbc/3.43.0.0/
   # Place sqlite-jdbc-3.43.0.0.jar in the lib/ folder
   ```

3. **Compile and run**
   
   **Windows:**
   ```bash
   run.bat
   ```
   
   **Linux/Mac:**
   ```bash
   chmod +x run.sh
   ./run.sh
   ```

   **Or manually:**
   ```bash
   # Compile
   javac -d bin -cp lib/sqlite-jdbc-3.43.0.0.jar src/models/*.java
   javac -d bin -cp lib/sqlite-jdbc-3.43.0.0.jar:bin src/database/*.java
   javac -d bin -cp lib/sqlite-jdbc-3.43.0.0.jar:bin src/gui/*.java
   javac -d bin -cp lib/sqlite-jdbc-3.43.0.0.jar:bin src/Main.java
   
   # Run (Windows)
   java -cp "lib/sqlite-jdbc-3.43.0.0.jar;bin" Main
   
   # Run (Linux/Mac)
   java -cp "lib/sqlite-jdbc-3.43.0.0.jar:bin" Main
   ```

---

## 🔑 Default Login Credentials

| Role | Email | Password |
|------|-------|----------|
| **Admin** | admin@gmail.com | admin123 |
| **Project Manager** | john@gmail.com | john123 |
| **Team Member** | alice@gmail.com | alice123 |
| **Team Member** | bob@gmail.com | bob123 |
| **Team Member** | carol@gmail.com | carol123 |

---

## 📁 Project Structure

```
OnlineProjectManagementTool/
├── src/                      # Source code
│   ├── models/              # Data models (User, Project, Task)
│   ├── database/            # Database layer (DAOs, Connection)
│   ├── gui/                 # Swing GUI components
│   └── Main.java            # Application entry point
├── docs/                     # Documentation
│   ├── ARCHITECTURE.md      # Architecture documentation
│   ├── INSTALLATION.md      # Detailed installation guide
│   ├── LEARNING_GUIDE.md    # Code examples & tutorials
│   └── database_schema.sql  # Database schema reference
├── lib/                      # External libraries
│   └── sqlite-jdbc-3.43.0.0.jar
├── bin/                      # Compiled classes (auto-generated)
├── .github/                  # GitHub workflows
│   └── workflows/
│       └── build.yml         # CI/CD configuration
├── run.bat                   # Windows build script
├── run.sh                    # Linux/Mac build script
├── .gitignore               # Git ignore rules
├── LICENSE                   # MIT License
├── CONTRIBUTING.md          # Contribution guidelines
├── QUICKSTART.md            # Quick start guide
└── README.md                # This file
```

---

## 🛠️ Technology Stack

| Component | Technology |
|-----------|------------|
| Language | Java 8+ |
| GUI Framework | Java Swing |
| Database | SQLite 3.43.0 |
| JDBC Driver | sqlite-jdbc-3.43.0.0 |
| Architecture | MVC Pattern, DAO Pattern |

---

## 🗄️ Database Schema

The application uses SQLite with three main tables:

### **Users Table**
- `id` (Primary Key)
- `name`, `email`, `password`
- `role` (ADMIN | PROJECT_MANAGER | TEAM_MEMBER)
- `created_date`

### **Projects Table**
- `id` (Primary Key)
- `title`, `description`
- `manager_id` (Foreign Key → users.id)
- `start_date`, `end_date`
- `status` (ACTIVE | COMPLETED | ON_HOLD)
- `created_date`

### **Tasks Table**
- `id` (Primary Key)
- `project_id` (Foreign Key → projects.id)
- `title`, `description`
- `assigned_to` (Foreign Key → users.id)
- `priority` (HIGH | MEDIUM | LOW)
- `status` (PENDING | IN_PROGRESS | COMPLETED)
- `due_date`, `created_date`

See [database_schema.sql](docs/database_schema.sql) for the complete SQL schema.

---

## 📖 Documentation

| Document | Description |
|----------|-------------|
| [Quick Start](QUICKSTART.md) | 5-minute setup guide |
| [Installation](docs/INSTALLATION.md) | Detailed installation steps |
| [Architecture](docs/ARCHITECTURE.md) | Design patterns & architecture |
| [Learning Guide](docs/LEARNING_GUIDE.md) | Code examples & tutorials |
| [Contributing](CONTRIBUTING.md) | Contribution guidelines |

---

## 🎯 Learning Outcomes

This project demonstrates:
- ✅ **Object-Oriented Programming** (Encapsulation, Inheritance, Polymorphism)
- ✅ **GUI Development** with Java Swing (JFrame, JTable, JTabbedPane)
- ✅ **Database Programming** (JDBC, SQLite, PreparedStatements)
- ✅ **MVC Architecture** Pattern
- ✅ **DAO Pattern** for Data Access
- ✅ **Event-Driven Programming** (ActionListeners, Event Handling)
- ✅ **User Authentication** & Role-Based Access Control

---

## 🤝 Contributing

Contributions are welcome! Please read [CONTRIBUTING.md](CONTRIBUTING.md) for guidelines.

1. Fork the project
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

---

## 🐛 Troubleshooting

### ClassNotFoundException: org.sqlite.JDBC
- **Solution**: Ensure `sqlite-jdbc-3.43.0.0.jar` is in the `lib/` folder and included in the classpath.

### Database locked error
- **Solution**: Close any other applications accessing the database file.

### GUI doesn't appear
- **Solution**: Ensure you're running with GUI support. On headless systems, use `java -Djava.awt.headless=false`.

### Compilation errors
- **Solution**: Compile in the correct order: models → database → gui → Main.java

For more help, see [INSTALLATION.md](docs/INSTALLATION.md).

---

## 🚀 Future Enhancements

- [ ] Email notifications for task assignments
- [ ] File attachments for tasks
- [ ] Gantt chart visualization
- [ ] Export reports to PDF/Excel
- [ ] Multi-language support
- [ ] Dark mode theme
- [ ] REST API integration
- [ ] Mobile app companion

---

## 📊 Project Statistics

- **14 Java Files** | **2,760+ Lines of Code**
- **3 User Roles** | **5 GUI Screens**
- **40+ Database Operations** | **3,000+ Lines of Documentation**

---

## 📝 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

---

## 🙏 Acknowledgments

- SQLite for the embedded database
- Java Swing for the GUI framework
- All contributors and users

---

**⭐ If you find this project helpful, please give it a star!**

**Made with ❤️ for learning Java development**
