package edu.course.lab06.generics;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BoxTest {
    @Test
    void boxOfString() {
        Box<String> box = new Box<>("hello");
        assertEquals("hello", box.get());
        box.set("world");
        assertEquals("world", box.get());
    }

    @Test
    void boxOfInteger() {
        Box<Integer> box = new Box<>(42);
        assertEquals(42, box.get());
        box.set(7);
        assertEquals(7, box.get());
    }

    @Test
    void nullIsRejected() {
        assertThrows(NullPointerException.class, () -> new Box<String>(null));
    }

}