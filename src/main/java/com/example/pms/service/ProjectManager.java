package com.example.pms.service;

import com.example.pms.model.Project;
import com.example.pms.model.Task;
import com.example.pms.notification.EmailNotificationService;
import com.example.pms.persistence.ProjectPersistence;
import com.example.pms.report.ProjectReporter;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class ProjectManager implements IProjectService {

    private final List<Project> projects = new ArrayList<>();
    private int nextProjectId = 1;

    private final ProjectPersistence persistence = new ProjectPersistence();
    private final ProjectReporter reporter = new ProjectReporter();
    private final EmailNotificationService notificationService;

    public ProjectManager() {
        this(new EmailNotificationService());
    }

    public ProjectManager(EmailNotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @Override
    public Project createProject(String name, String managerEmail) {
        if (!isValidProjectName(name)) {
            System.out.println("FEHLER: Projektname ungueltig: '" + name + "'");
            throw new IllegalArgumentException("Projektname ungueltig");
        }
        if (!isValidEmail(managerEmail)) {
            System.out.println("FEHLER: E-Mail ungueltig: '" + managerEmail + "'");
            throw new IllegalArgumentException("E-Mail ungueltig");
        }

        Project project = new Project(nextProjectId++, name, managerEmail);
        projects.add(project);

        notificationService.send(managerEmail, "Projekt erstellt",
                "Ihr Projekt '" + name + "' wurde erfolgreich angelegt.");
        System.out.println("Projekt erstellt: " + name);

        return project;
    }

    @Override
    public void addTask(int projectId, Task task) {
        Project project = findProject(projectId);

        if (task.getTitle() == null || task.getTitle().trim().isEmpty()) {
            throw new IllegalArgumentException("Task-Titel darf nicht leer sein.");
        }
        if (task.getDeadline() != null && task.getDeadline().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Deadline liegt in der Vergangenheit.");
        }

        project.addTask(task);

        notificationService.send(project.getManagerEmail(), "Neuer Task",
                "Task '" + task.getTitle() + "' wurde dem Projekt '" + project.getName() + "' hinzugefuegt.");
        System.out.println("Task hinzugefuegt: " + task.getTitle());
    }

    @Override
    public void completeTask(int projectId, int taskId) {
        Project project = findProject(projectId);
        Task task = findTask(project, taskId);

        task.setStatus("DONE");

        notificationService.send(project.getManagerEmail(), "Task abgeschlossen",
                "Task '" + task.getTitle() + "' wurde als erledigt markiert.");
        System.out.println("Task abgeschlossen: " + task.getTitle());
    }

    @Override
    public void save() {
        persistence.save(projects);
        System.out.println("Projekte gespeichert.");
    }

    @Override
    public void load() {
        projects.clear();
        projects.addAll(persistence.load());
        System.out.println("Projekte geladen: " + projects.size());
    }

    @Override
    public String generateReport(String format) {
        String report = reporter.generate(projects, format);
        System.out.println(report);
        return report;
    }

    @Override
    public List<Project> getProjects() {
        return projects;
    }

    public void printStatusReport() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd.MM.yyyy");
        System.out.println("====== PROJEKTBERICHT ======");
        for (Project p : projects) {
            long done = p.getTasks().stream().filter(t -> t.getStatus().equals("DONE")).count();
            System.out.printf("Projekt: %-20s Tasks: %d/%d erledigt%n",
                    p.getName(), done, p.getTaskCount());
            for (Task t : p.getTasks()) {
                String deadline = t.getDeadline() != null ? t.getDeadline().format(fmt) : "kein Datum";
                System.out.printf("  [%-4s] %-25s Faellig: %s  Zugewiesen: %s%n",
                        t.getStatus(), t.getTitle(), deadline, t.getAssignedTo());
            }
        }
        System.out.println("============================");
    }

    private boolean isValidEmail(String email) {
        return email != null && email.contains("@") && email.contains(".");
    }

    private boolean isValidProjectName(String name) {
        return name != null && name.trim().length() >= 3 && name.trim().length() <= 100;
    }

    private Project findProject(int projectId) {
        return projects.stream()
                .filter(p -> p.getId() == projectId)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Projekt nicht gefunden: " + projectId));
    }

    private Task findTask(Project project, int taskId) {
        return project.getTasks().stream()
                .filter(t -> t.getId() == taskId)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Task nicht gefunden: " + taskId));
    }
}
