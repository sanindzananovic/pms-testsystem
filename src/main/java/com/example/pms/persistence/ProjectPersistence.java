package com.example.pms.persistence;

import com.example.pms.model.Project;
import com.example.pms.model.Task;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ProjectPersistence {

    private static final String SAVE_FILE = "projects.csv";

    public void save(List<Project> projects) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(SAVE_FILE))) {
            for (Project p : projects) {
                writer.write("PROJECT;" + p.getId() + ";" + p.getName() + ";" + p.getManagerEmail());
                writer.newLine();
                for (Task t : p.getTasks()) {
                    writer.write("TASK;" + t.getId() + ";" + t.getTitle() + ";"
                            + t.getAssignedTo() + ";" + t.getDeadline() + ";" + t.getStatus());
                    writer.newLine();
                }
            }
        } catch (IOException e) {
            System.err.println("FEHLER beim Speichern: " + e.getMessage());
        }
    }

    public List<Project> load() {
        List<Project> projects = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(SAVE_FILE))) {
            String line;
            Project current = null;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts[0].equals("PROJECT")) {
                    current = new Project(Integer.parseInt(parts[1]), parts[2], parts[3]);
                    projects.add(current);
                } else if (parts[0].equals("TASK") && current != null) {
                    LocalDate deadline = "null".equals(parts[4]) ? null : LocalDate.parse(parts[4]);
                    Task task = new Task(Integer.parseInt(parts[1]), parts[2], "", parts[3], deadline);
                    task.setStatus(parts[5]);
                    current.addTask(task);
                }
            }
        } catch (IOException e) {
            System.err.println("FEHLER beim Laden: " + e.getMessage());
        }
        return projects;
    }
}
