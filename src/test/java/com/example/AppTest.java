package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class AppTest {
    @Test
    void returnsPersonalizedGreeting() {
        assertEquals("Hello, Tanusha!", App.greeting("Tanusha"));
    }

    @Test
    void usesDefaultForBlankName() {
        assertEquals("Hello, DevOps!", App.greeting("  "));
    }
}
