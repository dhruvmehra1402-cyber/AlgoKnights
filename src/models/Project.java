package models;

import java.sql.Timestamp;

public class Project {
    private int id;
    private String title;
    private String description;
    private int managerId;
    private String managerName; // For display purposes
    private Timestamp startDate;
    private Timestamp endDate;
    private String status; // ACTIVE, COMPLETED, ON_HOLD
    private Timestamp createdDate;

    // Constructors
    public Project() {
    }

    public Project(String title, String description, int managerId, Timestamp startDate, Timestamp endDate) {
        this.title = title;
        this.description = description;
        this.managerId = managerId;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = "ACTIVE";
    }

    public Project(int id, String title, String description, int managerId, String managerName, 
                   Timestamp startDate, Timestamp endDate, String status, Timestamp createdDate) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.managerId = managerId;
        this.managerName = managerName;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = status;
        this.createdDate = createdDate;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getManagerId() {
        return managerId;
    }

    public void setManagerId(int managerId) {
        this.managerId = managerId;
    }

    public String getManagerName() {
        return managerName;
    }

    public void setManagerName(String managerName) {
        this.managerName = managerName;
    }

    public Timestamp getStartDate() {
        return startDate;
    }

    public void setStartDate(Timestamp startDate) {
        this.startDate = startDate;
    }

    public Timestamp getEndDate() {
        return endDate;
    }

    public void setEndDate(Timestamp endDate) {
        this.endDate = endDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Timestamp getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Timestamp createdDate) {
        this.createdDate = createdDate;
    }

    @Override
    public String toString() {
        return "Project{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
