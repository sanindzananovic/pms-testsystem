package com.example.pms.report;

import com.example.pms.model.Project;
import com.example.pms.model.Task;

import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

public class ReportGenerator {

    private static final DateTimeFormatter FMT = DateTimeFormatter.ofPattern("dd.MM.yyyy");

    private final Map<String, Function<List<Project>, String>> formatRegistry;

    public ReportGenerator() {
        formatRegistry = new HashMap<>();
        formatRegistry.put("csv",   this::generateCsv);
        formatRegistry.put("html",  this::generateHtml);
        formatRegistry.put("plain", this::generatePlainText);
    }

    public String generateReport(List<Project> projects, String format) {
        Function<List<Project>, String> handler = formatRegistry.get(format);
        if (handler == null) {
            throw new IllegalArgumentException("Unbekanntes Format: " + format);
        }
        return handler.apply(projects);
    }

    private String generateCsv(List<Project> projects) {
        StringBuilder sb = new StringBuilder();
        sb.append("ProjektID;ProjektName;TaskID;TaskTitel;Status;Deadline;Zugewiesen\n");
        for (Project p : projects) {
            for (Task t : p.getTasks()) {
                sb.append(p.getId()).append(";")
                  .append(p.getName()).append(";")
                  .append(t.getId()).append(";")
                  .append(t.getTitle()).append(";")
                  .append(t.getStatus()).append(";")
                  .append(t.getDeadline() != null ? t.getDeadline().format(FMT) : "").append(";")
                  .append(t.getAssignedTo()).append("\n");
            }
        }
        return sb.toString();
    }

    private String generateHtml(List<Project> projects) {
        StringBuilder sb = new StringBuilder();
        sb.append("<html><body>\n");
        for (Project p : projects) {
            sb.append("<h2>").append(p.getName()).append("</h2>\n");
            sb.append("<table border='1'><tr><th>Task</th><th>Status</th>")
              .append("<th>Deadline</th><th>Zugewiesen</th></tr>\n");
            for (Task t : p.getTasks()) {
                String deadline = t.getDeadline() != null ? t.getDeadline().format(FMT) : "-";
                sb.append("<tr><td>").append(t.getTitle()).append("</td>")
                  .append("<td>").append(t.getStatus()).append("</td>")
                  .append("<td>").append(deadline).append("</td>")
                  .append("<td>").append(t.getAssignedTo()).append("</td></tr>\n");
            }
            sb.append("</table>\n");
        }
        sb.append("</body></html>");
        return sb.toString();
    }

    private String generatePlainText(List<Project> projects) {
        StringBuilder sb = new StringBuilder();
        for (Project p : projects) {
            long done = p.getTasks().stream().filter(t -> t.getStatus().equals("DONE")).count();
            sb.append("Projekt: ").append(p.getName())
              .append(" (").append(done).append("/").append(p.getTaskCount()).append(" erledigt)\n");
            for (Task t : p.getTasks()) {
                String deadline = t.getDeadline() != null ? t.getDeadline().format(FMT) : "kein Datum";
                sb.append(String.format("  [%-4s] %-25s  Faellig: %s%n",
                        t.getStatus(), t.getTitle(), deadline));
            }
        }
        return sb.toString();
    }
}
