package edu.course.lab02;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ProjectTaskTest {

    @Test
    void createsTaskAndUpdatesStateProperly() {
        ProjectTask task = new ProjectTask("TSK-1", "Setup CI", TaskStatus.NEW, 4);

        assertEquals("TSK-1", task.getId());
        assertEquals("Setup CI", task.getTitle());
        assertEquals(TaskStatus.NEW, task.getStatus());
        assertEquals(4, task.getEstimatedHours());
        assertFalse(task.isCompleted());

        task.changeStatus(TaskStatus.IN_PROGRESS);
        assertEquals(TaskStatus.IN_PROGRESS, task.getStatus());
        assertFalse(task.isCompleted());

        task.addEstimatedHours(2);
        assertEquals(6, task.getEstimatedHours());

        task.changeStatus(TaskStatus.DONE);
        assertTrue(task.isCompleted());
    }

    @Test
    void rejectsNullOrBlankIdAndTitle() {
        assertThrows(IllegalArgumentException.class, () -> new ProjectTask(null, "Title", TaskStatus.NEW, 3));
        assertThrows(IllegalArgumentException.class, () -> new ProjectTask("   ", "Title", TaskStatus.NEW, 3));
        assertThrows(IllegalArgumentException.class, () -> new ProjectTask("ID-1", null, TaskStatus.NEW, 3));
        assertThrows(IllegalArgumentException.class, () -> new ProjectTask("ID-1", "  ", TaskStatus.NEW, 3));
    }

    @Test
    void rejectsInvalidHoursAndStatus() {
        assertThrows(NullPointerException.class, () -> new ProjectTask("ID-1", "Title", null, 3));
        assertThrows(IllegalArgumentException.class, () -> new ProjectTask("ID-1", "Title", TaskStatus.NEW, 0));
        assertThrows(IllegalArgumentException.class, () -> new ProjectTask("ID-1", "Title", TaskStatus.NEW, -5));

        ProjectTask task = new ProjectTask("ID-1", "Title", TaskStatus.NEW, 3);
        assertThrows(NullPointerException.class, () -> task.changeStatus(null));
        assertThrows(IllegalArgumentException.class, () -> task.addEstimatedHours(0));
        assertThrows(IllegalArgumentException.class, () -> task.addEstimatedHours(-1));
    }
}
