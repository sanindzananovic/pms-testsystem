package com.example.pms.model;

import java.util.ArrayList;
import java.util.List;

public class Project {

    private final int id;
    private final String name;
    private final String managerEmail;
    private final List<Task> tasks = new ArrayList<>();

    public Project(int id, String name, String managerEmail) {
        this.id = id;
        this.name = name;
        this.managerEmail = managerEmail;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getManagerEmail() { return managerEmail; }

    public void addTask(Task task) {
        tasks.add(task);
    }

    public List<Task> getTasks() {
        return tasks;
    }

    public int getTaskCount() {
        return tasks.size();
    }
}
