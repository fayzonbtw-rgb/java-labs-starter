package edu.course.lab03;

public class DeadlinePriorityPolicy implements PriorityPolicy {
    private final int urgentWindowDays;

    public DeadlinePriorityPolicy(int urgentWindowDays) {
        if (urgentWindowDays <= 0) {
            throw new IllegalArgumentException("Urgent window days must be positive");
        }
        this.urgentWindowDays = urgentWindowDays;
    }

    public int calculatePriority(ProjectTask task, int daysUntilDeadline) {
        if (task == null) {
            throw new IllegalArgumentException("Task must not be null");
        }
        if (task.status() == TaskStatus.DONE) {
            return 0;
        }
        int urgency = urgentWindowDays - daysUntilDeadline;
        return Math.max(urgency, 1);
    }

    @Override
    public int calculatePriority(ProjectTask task) {
        if (task == null) {
            throw new IllegalArgumentException("Task must not be null");
        }
        if (task.status() == TaskStatus.DONE) {
            return 0;
        }
        int estimatedDaysLeft = Math.max(task.effortHours(), 1);
        return calculatePriority(task, estimatedDaysLeft);
    }
}
