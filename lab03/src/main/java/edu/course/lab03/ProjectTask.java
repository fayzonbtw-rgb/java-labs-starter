package edu.course.lab03;

public record ProjectTask(String title, int effortHours, TaskStatus status) {
    public ProjectTask {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Task title must not be null or blank");
        }
        if (effortHours < 0) {
            throw new IllegalArgumentException("Effort hours must not be negative");
        }
        if (status == null) {
            throw new IllegalArgumentException("Task status must not be null");
        }
        title = title.trim();
    }
}
