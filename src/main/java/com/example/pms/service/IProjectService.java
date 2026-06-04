package com.example.pms.service;

import com.example.pms.model.Project;
import com.example.pms.model.Task;

import java.util.List;

public interface IProjectService {

    Project createProject(String name, String managerEmail);

    void addTask(int projectId, Task task);

    void completeTask(int projectId, int taskId);

    void save();

    void load();

    String generateReport(String format);

    List<Project> getProjects();
}
