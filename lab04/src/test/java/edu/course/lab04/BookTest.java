package edu.course.lab04;

import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class BookTest {

    @Test
    void lookupInHashMapWorksByEqualIsbn() {
        Map<Book, String> shelf = new HashMap<>();
        Book first = new Book("978-0134685991", "Effective Java");
        Book sameIsbnDifferentTitle = new Book("978-0134685991", "Effective Java (3rd ed.)");

        shelf.put(first, "Shelf A1");

        assertEquals(first, sameIsbnDifferentTitle);
        assertEquals(first.hashCode(), sameIsbnDifferentTitle.hashCode());
        assertEquals("Shelf A1", shelf.get(sameIsbnDifferentTitle));
    }

    @Test
    void booksWithDifferentIsbnAreNotEqual() {
        Book book1 = new Book("978-0134685991", "Effective Java");
        Book book2 = new Book("978-0201633610", "Design Patterns");

        assertNotEquals(book1, book2);
        assertNull(new HashMap<Book, String>().put(book1, "Shelf A1"));
    }
}