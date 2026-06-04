package com.example.pms.report;

import com.example.pms.model.Project;

import java.util.List;

public class ProjectReporter {

    private final ReportGenerator reportGenerator = new ReportGenerator();

    public String generate(List<Project> projects, String format) {
        return reportGenerator.generateReport(projects, format);
    }
}
