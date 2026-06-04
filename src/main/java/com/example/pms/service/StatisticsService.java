package com.example.pms.service;

import com.example.pms.model.Project;
import com.example.pms.model.Task;
import com.example.pms.report.ReportGenerator;

import java.util.List;

public class StatisticsService implements IProjectService {

    private final List<Project> projects;
    private final ReportGenerator reportGenerator;

    public StatisticsService(List<Project> projects) {
        this(projects, new ReportGenerator());
    }

    public StatisticsService(List<Project> projects, ReportGenerator reportGenerator) {
        this.projects = projects;
        this.reportGenerator = reportGenerator;
    }

    public double computeCompletionRate(int projectId) {
        Project project = findProject(projectId);
        if (project.getTaskCount() == 0) {
            return 0.0;
        }
        long done = project.getTasks().stream()
                .filter(t -> "DONE".equals(t.getStatus()))
                .count();
        return (double) done / project.getTaskCount();
    }

    public int countOpenTasks() {
        return (int) projects.stream()
                .flatMap(p -> p.getTasks().stream())
                .filter(t -> "OPEN".equals(t.getStatus()))
                .count();
    }

    public int getTotalTaskCount() {
        return projects.stream().mapToInt(Project::getTaskCount).sum();
    }

    @Override
    public List<Project> getProjects() {
        return projects;
    }

    @Override
    public String generateReport(String format) {
        return reportGenerator.generateReport(projects, format);
    }

    @Override
    public Project createProject(String name, String managerEmail) {
        return null;
    }

    @Override
    public void addTask(int projectId, Task task) {
    }

    @Override
    public void completeTask(int projectId, int taskId) {
        throw new UnsupportedOperationException("StatisticsService verwaltet keine Tasks.");
    }

    @Override
    public void save() {
        throw new UnsupportedOperationException("StatisticsService unterstuetzt keine Persistenz.");
    }

    @Override
    public void load() {
    }

    private Project findProject(int projectId) {
        return projects.stream()
                .filter(p -> p.getId() == projectId)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Projekt nicht gefunden: " + projectId));
    }
}
