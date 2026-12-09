package edu.course.lab02;

public record TaskId(String value) {
    public TaskId {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("TaskId must not be null or blank");
        }
        value = value.trim();
    }

    @Override
    public String toString() {
        return value;
    }
}