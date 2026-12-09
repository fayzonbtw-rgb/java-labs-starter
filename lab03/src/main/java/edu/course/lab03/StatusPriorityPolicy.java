package edu.course.lab03;

public class StatusPriorityPolicy implements PriorityPolicy {
    @Override
    public int calculatePriority(ProjectTask task) {
        if (task == null) {
            throw new IllegalArgumentException("Task must not be null");
        }
        return switch (task.status()) {
            case BLOCKED -> 40;
            case IN_PROGRESS -> 30;
            case BACKLOG -> 20;
            case DONE -> 10;
        };
    }
}
