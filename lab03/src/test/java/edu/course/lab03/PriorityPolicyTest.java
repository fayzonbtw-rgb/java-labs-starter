package edu.course.lab03;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PriorityPolicyTest {

    @Test
    void effortPriorityPolicyGivesHigherPriorityToShorterTask() {
        PriorityPolicy policy = new EffortPriorityPolicy(20);
        ProjectTask shortTask = new ProjectTask("Fix bug", 2, TaskStatus.BACKLOG);
        ProjectTask longTask = new ProjectTask("Refactor core", 12, TaskStatus.BACKLOG);

        assertTrue(policy.calculatePriority(shortTask) > policy.calculatePriority(longTask));
        assertEquals(18, policy.calculatePriority(shortTask));
        assertEquals(2, shortTask.effortHours());
    }

    @Test
    void effortPriorityPolicyRejectsInvalidInput() {
        assertThrows(IllegalArgumentException.class, () -> new EffortPriorityPolicy(0));
        PriorityPolicy policy = new EffortPriorityPolicy(10);
        assertThrows(IllegalArgumentException.class, () -> policy.calculatePriority(null));
    }

    @Test
    void statusPriorityPolicyRanksActiveOrBlockedHigherThanDone() {
        PriorityPolicy policy = new StatusPriorityPolicy();
        ProjectTask blockedTask = new ProjectTask("DB migration", 6, TaskStatus.BLOCKED);
        ProjectTask inProgressTask = new ProjectTask("API endpoint", 4, TaskStatus.IN_PROGRESS);
        ProjectTask doneTask = new ProjectTask("Setup repo", 1, TaskStatus.DONE);

        assertTrue(policy.calculatePriority(blockedTask) > policy.calculatePriority(inProgressTask));
        assertTrue(policy.calculatePriority(inProgressTask) > policy.calculatePriority(doneTask));
    }

    @Test
    void statusPriorityPolicyRejectsNullTask() {
        PriorityPolicy policy = new StatusPriorityPolicy();
        assertThrows(IllegalArgumentException.class, () -> policy.calculatePriority(null));
    }

    @Test
    void taskPrioritizerSwitchesBehaviorByInjectedPolicy() {
        ProjectTask quickDoneTask = new ProjectTask("Small hotfix", 1, TaskStatus.DONE);
        ProjectTask heavyBlockedTask = new ProjectTask("Big schema change", 15, TaskStatus.BLOCKED);

        TaskPrioritizer byEffort = new TaskPrioritizer(new EffortPriorityPolicy(20));
        assertEquals(quickDoneTask, byEffort.pickHigherPriority(quickDoneTask, heavyBlockedTask));

        TaskPrioritizer byStatus = new TaskPrioritizer(new StatusPriorityPolicy());
        assertEquals(heavyBlockedTask, byStatus.pickHigherPriority(quickDoneTask, heavyBlockedTask));
    }
    @Test
    void deadlinePriorityPolicyGivesHigherPriorityToCloserDeadlineAndZeroToDone() {
        DeadlinePriorityPolicy policy = new DeadlinePriorityPolicy(10);
        ProjectTask urgentTask = new ProjectTask("Hotfix deploy", 2, TaskStatus.IN_PROGRESS);
        ProjectTask laterTask = new ProjectTask("Write docs", 8, TaskStatus.BACKLOG);
        ProjectTask doneTask = new ProjectTask("Old ticket", 1, TaskStatus.DONE);

        assertTrue(policy.calculatePriority(urgentTask, 2) > policy.calculatePriority(laterTask, 7));
        assertEquals(0, policy.calculatePriority(doneTask, 1));
    }

    @Test
    void deadlinePriorityPolicyRejectsInvalidInput() {
        assertThrows(IllegalArgumentException.class, () -> new DeadlinePriorityPolicy(0));
        DeadlinePriorityPolicy policy = new DeadlinePriorityPolicy(5);
        assertThrows(IllegalArgumentException.class, () -> policy.calculatePriority(null, 2));
        assertThrows(IllegalArgumentException.class, () -> policy.calculatePriority(null));
    }

    @Test
    void taskPrioritizerWorksWithDeadlinePolicy() {
        ProjectTask soonTask = new ProjectTask("Fix auth", 2, TaskStatus.IN_PROGRESS);
        ProjectTask farTask = new ProjectTask("Big refactor", 15, TaskStatus.BACKLOG);

        TaskPrioritizer prioritizer = new TaskPrioritizer(new DeadlinePriorityPolicy(14));
        assertEquals(soonTask, prioritizer.pickHigherPriority(soonTask, farTask));
    }
}
