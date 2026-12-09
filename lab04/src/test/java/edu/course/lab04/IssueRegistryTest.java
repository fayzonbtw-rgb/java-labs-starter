package edu.course.lab04;

import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class IssueRegistryTest {

    // Учебный изменяемый ключ ТОЛЬКО для эксперимента №5 (не использовать в проде и реестре)
    private static final class MutableIssueKey {
        private String projectCode;
        private int number;

        private MutableIssueKey(String projectCode, int number) {
            this.projectCode = projectCode;
            this.number = number;
        }

        private void setNumber(int number) {
            this.number = number;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof MutableIssueKey other)) {
                return false;
            }
            return number == other.number && Objects.equals(projectCode, other.projectCode);
        }

        @Override
        public int hashCode() {
            return Objects.hash(projectCode, number);
        }
    }

    // Учебный ключ с намеренно фиксированным hashCode для эксперимента №3 (коллизия)
    private static final class CollidingIssueKey {
        private final String projectCode;
        private final int number;

        private CollidingIssueKey(String projectCode, int number) {
            this.projectCode = projectCode;
            this.number = number;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (!(o instanceof CollidingIssueKey other)) {
                return false;
            }
            return number == other.number && Objects.equals(projectCode, other.projectCode);
        }

        @Override
        public int hashCode() {
            return 42;
        }
    }

    @Test
    void registryBasicOperationsWork() {
        IssueRegistry registry = new IssueRegistry();
        IssueId id1 = new IssueId("CORE", 101);
        IssueId id2 = new IssueId("CORE", 102);
        ProjectTask task1 = new ProjectTask("Fix login bug", 4);
        ProjectTask task2 = new ProjectTask("Add pagination", 6);

        registry.put(id1, task1);
        registry.put(id2, task2);

        assertEquals(2, registry.size());
        assertTrue(registry.containsKey(id1));
        assertEquals(task1, registry.get(id1));

        assertEquals(task1, registry.remove(id1));
        assertFalse(registry.containsKey(id1));
        assertNull(registry.get(id1));
        assertEquals(1, registry.size());
    }

    @Test
    void experiment1_twoEqualKeysFindSameValue() {
        IssueRegistry registry = new IssueRegistry();
        IssueId keyA = new IssueId("API", 12);
        IssueId keyB = new IssueId("API", 12);
        ProjectTask task = new ProjectTask("Implement rate limiter", 5);

        registry.put(keyA, task);

        assertEquals(keyA, keyB);
        assertEquals(keyA.hashCode(), keyB.hashCode());
        assertEquals(task, registry.get(keyB));
    }

    @Test
    void experiment2_puttingEqualKeyReplacesValueWithoutIncreasingSize() {
        IssueRegistry registry = new IssueRegistry();
        IssueId key1 = new IssueId("DB", 7);
        IssueId key2 = new IssueId("DB", 7);
        ProjectTask initialTask = new ProjectTask("Draft schema", 2);
        ProjectTask updatedTask = new ProjectTask("Finalize schema & indexes", 8);

        registry.put(key1, initialTask);
        registry.put(key2, updatedTask);

        assertEquals(1, registry.size());
        assertEquals(updatedTask, registry.get(key1));
        assertEquals(updatedTask, registry.get(key2));
    }

    @Test
    void experiment3_unequalKeysWithSameHashCodeStoreDistinctValues() {
        Map<CollidingIssueKey, ProjectTask> map = new HashMap<>();
        CollidingIssueKey k1 = new CollidingIssueKey("APP", 1);
        CollidingIssueKey k2 = new CollidingIssueKey("APP", 2);
        ProjectTask t1 = new ProjectTask("Task one", 3);
        ProjectTask t2 = new ProjectTask("Task two", 4);

        assertEquals(k1.hashCode(), k2.hashCode());
        assertNotEquals(k1, k2);

        map.put(k1, t1);
        map.put(k2, t2);

        assertEquals(2, map.size());
        assertEquals(t1, map.get(k1));
        assertEquals(t2, map.get(k2));
    }

    @Test
    void experiment4_equalsWithNullAndDifferentTypeReturnsFalse() {
        IssueId id = new IssueId("WEB", 55);

        assertFalse(id.equals(null));
        assertFalse(id.equals("WEB-55"));
    }

    @Test
    void experiment5_mutatingKeyBreaksLookupInHashMap() {
        Map<MutableIssueKey, ProjectTask> map = new HashMap<>();
        MutableIssueKey key = new MutableIssueKey("LAB", 10);
        ProjectTask task = new ProjectTask("Investigate hash contract", 3);

        map.put(key, task);
        assertEquals(task, map.get(key));

        key.setNumber(999);

        assertNull(map.get(key));
        assertFalse(map.containsKey(key));
    }
}