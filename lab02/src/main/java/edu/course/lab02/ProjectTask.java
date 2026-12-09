package edu.course.lab02;

import java.util.Objects;

public class ProjectTask {
    private final String id;
    private final String title;
    private TaskStatus status;
    private int estimatedHours;

    public ProjectTask(String id, String title, TaskStatus status, int estimatedHours) {
        this.id = validateNonBlank(id, "Task id must not be null or blank");
        this.title = validateNonBlank(title, "Task title must not be null or blank");
        this.status = Objects.requireNonNull(status, "Task status must not be null");
        if (estimatedHours <= 0) {
            throw new IllegalArgumentException("Estimated hours must be positive");
        }
        this.estimatedHours = estimatedHours;
    }

    public void changeStatus(TaskStatus newStatus) {
        this.status = Objects.requireNonNull(newStatus, "New status must not be null");
    }

    public boolean isCompleted() {
        return this.status == TaskStatus.DONE;
    }

    public void addEstimatedHours(int additionalHours) {
        if (additionalHours <= 0) {
            throw new IllegalArgumentException("Additional hours must be positive");
        }
        this.estimatedHours += additionalHours;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public TaskStatus getStatus() {
        return status;
    }

    public int getEstimatedHours() {
        return estimatedHours;
    }

    private static String validateNonBlank(String value, String message) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(message);
        }
        return value.trim();
    }
}
