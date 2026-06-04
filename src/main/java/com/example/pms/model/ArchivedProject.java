package com.example.pms.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Ein archiviertes Projekt. Neu eingehende Tasks werden hier zunaechst
 * in einer separaten Liste gesammelt, bevor sie weiterverarbeitet werden.
 */
public class ArchivedProject extends Project {

    private final List<Task> pendingTasks = new ArrayList<>();

    public ArchivedProject(int id, String name, String managerEmail) {
        super(id, name, managerEmail);
    }

    @Override
    public void addTask(Task task) {
        pendingTasks.add(task);
    }

    public List<Task> getPendingTasks() {
        return pendingTasks;
    }
}
