package com.example.pms.model;

import java.time.LocalDate;

public class Task {

    private final int id;
    private String title;
    private String description;
    private String assignedTo;
    private LocalDate deadline;
    private String status;

    public Task(int id, String title, String description, String assignedTo, LocalDate deadline) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.assignedTo = assignedTo;
        this.deadline = deadline;
        this.status = "OPEN";
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getAssignedTo() { return assignedTo; }
    public void setAssignedTo(String assignedTo) { this.assignedTo = assignedTo; }
    public LocalDate getDeadline() { return deadline; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
