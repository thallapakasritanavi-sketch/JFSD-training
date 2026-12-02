package com.FSD.IncidentReportingSystem.dto;

public class IncidentResponse {

    private String id;
    private String title;
    private String description;
    private String priority;
    private String status;
    private String reporterId;
    private String assignedResolverId;

    public IncidentResponse() {
    }

    public IncidentResponse(
            String id,
            String title,
            String description,
            String priority,
            String status,
            String reporterId,
            String assignedResolverId) {

        this.id = id;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.status = status;
        this.reporterId = reporterId;
        this.assignedResolverId = assignedResolverId;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getPriority() { return priority; }
    public String getStatus() { return status; }
    public String getReporterId() { return reporterId; }
    public String getAssignedResolverId() { return assignedResolverId; }
}


