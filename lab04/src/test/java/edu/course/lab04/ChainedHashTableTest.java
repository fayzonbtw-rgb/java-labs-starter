package edu.course.lab04;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class ChainedHashTableTest {

    @Test
    void putGetReplaceAndRemoveWorkWithEqualKeys() {
        ChainedHashTable table = new ChainedHashTable();
        IssueId k1 = new IssueId("CORE", 1);
        IssueId k1Copy = new IssueId("CORE", 1);
        ProjectTask t1 = new ProjectTask("Setup CI", 2);
        ProjectTask t1Updated = new ProjectTask("Setup CI & CD", 5);

        assertNull(table.put(k1, t1));
        assertEquals(1, table.size());
        assertTrue(table.containsKey(k1Copy));
        assertEquals(t1, table.get(k1Copy));

        assertEquals(t1, table.put(k1Copy, t1Updated));
        assertEquals(1, table.size());
        assertEquals(t1Updated, table.get(k1));

        assertEquals(t1Updated, table.remove(k1Copy));
        assertEquals(0, table.size());
        assertFalse(table.containsKey(k1));
        assertNull(table.get(k1));
    }

    @Test
    void handlesCollisionsInSameBucket() {
        // Capacity 1 forces all keys into bucket 0 (collision chain)
        ChainedHashTable table = new ChainedHashTable(1);
        IssueId id1 = new IssueId("API", 10);
        IssueId id2 = new IssueId("API", 20);
        IssueId id3 = new IssueId("API", 30);

        ProjectTask task1 = new ProjectTask("Auth endpoint", 3);
        ProjectTask task2 = new ProjectTask("Users endpoint", 4);
        ProjectTask task3 = new ProjectTask("Audit log", 6);

        table.put(id1, task1);
        table.put(id2, task2);
        table.put(id3, task3);

        assertEquals(3, table.size());
        assertEquals(task1, table.get(id1));
        assertEquals(task2, table.get(id2));
        assertEquals(task3, table.get(id3));

        assertEquals(task2, table.remove(id2));
        assertEquals(2, table.size());
        assertNull(table.get(id2));
        assertEquals(task1, table.get(id1));
        assertEquals(task3, table.get(id3));
    }
}

