package edu.course.lab02;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ExtraLab02Test {

    @Test
    void taskIdIsValueObjectAndValidatesInput() {
        TaskId a = new TaskId("  TASK-101 ");
        TaskId b = new TaskId("TASK-101");

        assertEquals("TASK-101", a.value());
        assertEquals(a, b);
        assertEquals(a.hashCode(), b.hashCode());

        assertThrows(IllegalArgumentException.class, () -> new TaskId(null));
        assertThrows(IllegalArgumentException.class, () -> new TaskId("   "));
    }

}

