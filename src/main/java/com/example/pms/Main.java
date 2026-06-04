package com.example.pms;

import com.example.pms.model.ArchivedProject;
import com.example.pms.model.Project;
import com.example.pms.model.Task;
import com.example.pms.report.ReportGenerator;
import com.example.pms.service.ProjectManager;
import com.example.pms.service.StatisticsService;

import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {
        ProjectManager pm = new ProjectManager();

        Project projekt = pm.createProject("Website Relaunch", "chef@firma.at");

        pm.addTask(projekt.getId(),
                new Task(1, "Anforderungen sammeln", "Stakeholder-Interviews durchfuehren",
                        "anna@firma.at", LocalDate.now().plusDays(7)));
        pm.addTask(projekt.getId(),
                new Task(2, "Datenbankschema entwerfen", "ER-Diagramm erstellen",
                        "bob@firma.at", LocalDate.now().plusDays(14)));
        pm.addTask(projekt.getId(),
                new Task(3, "Frontend entwickeln", "React-Komponenten bauen",
                        "clara@firma.at", LocalDate.now().plusDays(30)));

        pm.completeTask(projekt.getId(), 1);

        pm.printStatusReport();

        ReportGenerator generator = new ReportGenerator();
        System.out.println("\n--- Plain Text ---");
        System.out.println(generator.generateReport(pm.getProjects(), "plain"));
        System.out.println("\n--- CSV ---");
        System.out.println(generator.generateReport(pm.getProjects(), "csv"));
        System.out.println("\n--- HTML ---");
        System.out.println(generator.generateReport(pm.getProjects(), "html"));

        // Archiviertes Projekt
        ArchivedProject archiv = new ArchivedProject(99, "Altprojekt", "alt@firma.at");
        archiv.addTask(new Task(50, "Archiv-Task", "", "max@firma.at", LocalDate.now().plusDays(3)));
        System.out.println("\nArchivedProject.getTasks().size() = " + archiv.getTasks().size());
        System.out.println("ArchivedProject.getPendingTasks().size() = " + archiv.getPendingTasks().size());

        // Statistik
        StatisticsService stats = new StatisticsService(pm.getProjects());
        System.out.printf("%nFertigstellungsgrad: %.0f%%%n", stats.computeCompletionRate(projekt.getId()) * 100);
        System.out.println("Offene Tasks gesamt: " + stats.countOpenTasks());

        pm.save();
    }
}
