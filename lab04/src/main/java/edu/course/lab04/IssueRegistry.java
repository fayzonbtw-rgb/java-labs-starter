package edu.course.lab04;

import java.util.HashMap;
import java.util.Map;

public class IssueRegistry {
    private final Map<IssueId, ProjectTask> issues = new HashMap<>();

    public void put(IssueId id, ProjectTask task) {
        if (id == null || task == null) {
            throw new IllegalArgumentException("IssueId and ProjectTask must not be null");
        }
        issues.put(id, task);
    }

    public ProjectTask get(IssueId id) {
        if (id == null) {
            return null;
        }
        return issues.get(id);
    }

    public ProjectTask remove(IssueId id) {
        if (id == null) {
            return null;
        }
        return issues.remove(id);
    }

    public boolean containsKey(IssueId id) {
        if (id == null) {
            return false;
        }
        return issues.containsKey(id);
    }

    public int size() {
        return issues.size();
    }
}
