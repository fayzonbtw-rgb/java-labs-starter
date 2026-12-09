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
}
