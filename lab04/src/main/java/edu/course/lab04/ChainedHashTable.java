package edu.course.lab04;

public class ChainedHashTable {
    private static final int DEFAULT_CAPACITY = 16;

    private static final class Entry {
        private final IssueId key;
        private ProjectTask value;
        private Entry next;

        private Entry(IssueId key, ProjectTask value, Entry next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    private Entry[] buckets;
    private int size;

    public ChainedHashTable() {
        this(DEFAULT_CAPACITY);
    }

    @SuppressWarnings("unchecked")
    public ChainedHashTable(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be positive");
        }
        this.buckets = new Entry[capacity];
        this.size = 0;
    }

    private int bucketIndex(IssueId key) {
        int hash = key.hashCode();
        int spread = hash ^ (hash >>> 16);
        return (spread & 0x7fffffff) % buckets.length;
    }

    public ProjectTask put(IssueId key, ProjectTask value) {
        if (key == null || value == null) {
            throw new IllegalArgumentException("Key and value must not be null");
        }
        int index = bucketIndex(key);
        Entry current = buckets[index];
        while (current != null) {
            if (current.key.equals(key)) {
                ProjectTask previous = current.value;
                current.value = value;
                return previous;
            }
            current = current.next;
        }
        buckets[index] = new Entry(key, value, buckets[index]);
        size++;
        return null;
    }

    public ProjectTask get(IssueId key) {
        if (key == null) {
            return null;
        }
        int index = bucketIndex(key);
        Entry current = buckets[index];
        while (current != null) {
            if (current.key.equals(key)) {
                return current.value;
            }
            current = current.next;
        }
        return null;
    }

    public boolean containsKey(IssueId key) {
        return get(key) != null;
    }

    public ProjectTask remove(IssueId key) {
        if (key == null) {
            return null;
        }
        int index = bucketIndex(key);
        Entry current = buckets[index];
        Entry prev = null;
        while (current != null) {
            if (current.key.equals(key)) {
                if (prev == null) {
                    buckets[index] = current.next;
                } else {
                    prev.next = current.next;
                }
                size--;
                return current.value;
            }
            prev = current;
            current = current.next;
        }
        return null;
    }

    public int size() {
        return size;
    }
}
