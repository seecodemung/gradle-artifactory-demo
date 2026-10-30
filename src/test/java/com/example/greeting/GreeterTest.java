package com.example.greeting;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GreeterTest {

    private final Greeter greeter = new Greeter();

    @Test
    void greetsByName() {
        assertEquals("Hello, Jonathan!", greeter.greet("Jonathan"));
    }

    @Test
    void defaultsToWorldWhenNameMissing() {
        assertEquals("Hello, world!", greeter.greet(null));
        assertEquals("Hello, world!", greeter.greet("   "));
    }

    @Test
    void returnsJson() {
        assertEquals("{\"message\":\"Hello, Jonathan!\"}", greeter.greetJson("Jonathan"));
    }
}
