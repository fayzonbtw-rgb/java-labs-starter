package edu.course.lab03;

public class EffortPriorityPolicy implements PriorityPolicy {
    private final int maxEffortHours;

    public EffortPriorityPolicy(int maxEffortHours) {
        if (maxEffortHours <= 0) {
            throw new IllegalArgumentException("Max effort hours must be positive");
        }
        this.maxEffortHours = maxEffortHours;
    }

    @Override
    public int calculatePriority(ProjectTask task) {
        if (task == null) {
            throw new IllegalArgumentException("Task must not be null");
        }
        return maxEffortHours - task.effortHours();
    }
}
