package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AppTest {

    @Test
    void testGreet() {
        assertEquals("Hello, World!", App.greet("World"));
        assertEquals("Hello, Anonymous!", App.greet(""));
    }

    @Test
    void testAdd() {
        assertEquals(5, App.add(2, 3));
    }

    @Test
    void testEven() {
        assertTrue(App.isEven(2));
        assertFalse(App.isEven(3));
    }
}
