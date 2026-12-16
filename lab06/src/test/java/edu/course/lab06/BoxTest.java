package edu.course.lab06;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BoxTest {

    @Test
    void shouldStoreString() {
        Box<String> box = new Box<>("Hello");

        assertEquals("Hello", box.get());

        box.set("World");

        assertEquals("World", box.get());
    }

    @Test
    void shouldStoreInteger() {
        Box<Integer> box = new Box<>(10);

        assertEquals(10, box.get());

        box.set(20);

        assertEquals(20, box.get());
    }

    // Box<String> box = new Box<>(10);
    // Эта строка не скомпилируется, потому что типы не совпадают.
}