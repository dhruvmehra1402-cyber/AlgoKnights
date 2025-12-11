-- Online Project Management Tool Database Schema
-- SQLite Database

-- Users Table
CREATE TABLE IF NOT EXISTS users (
    id INTEGER PRIMARY KEY,
    name TEXT NOT NULL,
    email TEXT UNIQUE NOT NULL,
    password TEXT NOT NULL,
    role TEXT NOT NULL,
    created_date DATETIME DEFAULT CURRENT_TIMESTAMP
);

-- Projects Table
CREATE TABLE IF NOT EXISTS projects (
    id INTEGER PRIMARY KEY,
    title TEXT NOT NULL,
    description TEXT,
    manager_id INTEGER NOT NULL,
    start_date TEXT,
    end_date TEXT,
    status TEXT DEFAULT 'ACTIVE',
    created_date DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY(manager_id) REFERENCES users(id)
);

-- Tasks Table
CREATE TABLE IF NOT EXISTS tasks (
    id INTEGER PRIMARY KEY,
    project_id INTEGER NOT NULL,
    title TEXT NOT NULL,
    description TEXT,
    assigned_to INTEGER NOT NULL,
    priority TEXT DEFAULT 'MEDIUM',
    status TEXT DEFAULT 'PENDING',
    due_date TEXT,
    created_date DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY(project_id) REFERENCES projects(id),
    FOREIGN KEY(assigned_to) REFERENCES users(id)
);

-- Settings Table (Optional - for system-wide settings)
CREATE TABLE IF NOT EXISTS settings (
    key TEXT PRIMARY KEY,
    value TEXT,
    updated_date DATETIME DEFAULT CURRENT_TIMESTAMP
);

-- Sample Data Insertion (Optional - for testing)
-- Admin User
INSERT OR IGNORE INTO users (name, email, password, role) 
VALUES ('Admin User', 'admin@gmail.com', 'admin123', 'ADMIN');

-- Project Manager
INSERT OR IGNORE INTO users (name, email, password, role) 
VALUES ('John Manager', 'john@gmail.com', 'john123', 'PROJECT_MANAGER');

-- Team Members
INSERT OR IGNORE INTO users (name, email, password, role) 
VALUES ('Alice Smith', 'alice@gmail.com', 'alice123', 'TEAM_MEMBER');

INSERT OR IGNORE INTO users (name, email, password, role) 
VALUES ('Bob Johnson', 'bob@gmail.com', 'bob123', 'TEAM_MEMBER');

INSERT OR IGNORE INTO users (name, email, password, role) 
VALUES ('Carol White', 'carol@gmail.com', 'carol123', 'TEAM_MEMBER');
