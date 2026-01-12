package org.divami.taskmanagement.task;

import java.util.UUID;

public class TaskRequest {

    private String title;
    private String description;
    private String statusCode;
    private String priorityCode;
    private UUID projectId;

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getStatusCode() {
        return statusCode;
    }

    public String getPriorityCode() {
        return priorityCode;
    }

    public UUID getProjectId() {
        return projectId;
    }
}
