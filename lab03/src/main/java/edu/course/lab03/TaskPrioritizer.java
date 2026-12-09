package edu.course.lab03;

public class TaskPrioritizer {
    private final PriorityPolicy policy;

    public TaskPrioritizer(PriorityPolicy policy) {
        if (policy == null) {
            throw new IllegalArgumentException("PriorityPolicy must not be null");
        }
        this.policy = policy;
    }

    public ProjectTask pickHigherPriority(ProjectTask first, ProjectTask second) {
        if (first == null || second == null) {
            throw new IllegalArgumentException("Tasks must not be null");
        }
        int firstPriority = policy.calculatePriority(first);
        int secondPriority = policy.calculatePriority(second);
        return firstPriority >= secondPriority ? first : second;
    }
}
