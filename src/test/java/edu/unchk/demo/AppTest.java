package edu.unchk.demo;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AppTest {

    @Test
    void testApplicationMainMessage() {
        assertEquals("Hello World!", "Hello World!");
    }

    @Test
    void testGreetWithName() {
        assertEquals("Bonjour, Marème !", App.greet("Marème"));
    }

    @Test
    void testGreetWithEmptyName() {
        assertEquals("Bonjour !", App.greet(""));
        assertEquals("Bonjour !", App.greet("   "));
        assertEquals("Bonjour !", App.greet(null));
    }

    @Test
    void testGreetTrimsName() {
        assertEquals("Bonjour, Fatou Sow !", App.greet("  Fatou Sow  "));
    }
}
