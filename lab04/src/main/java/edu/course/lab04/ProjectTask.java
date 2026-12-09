package edu.course.lab04;

public final class ProjectTask {
    private final String title;
    private final int effortHours;

    public ProjectTask(String title, int effortHours) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title must not be null or blank");
        }
        if (effortHours < 0) {
            throw new IllegalArgumentException("Effort hours must not be negative");
        }
        this.title = title;
        this.effortHours = effortHours;
    }

    public String getTitle() {
        return title;
    }

    public int getEffortHours() {
        return effortHours;
    }
}