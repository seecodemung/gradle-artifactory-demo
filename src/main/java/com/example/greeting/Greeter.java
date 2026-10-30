package com.example.greeting;

import com.google.gson.Gson;
import java.util.Map;

/** Builds greeting messages as JSON. Kept separate from the HTTP code so it's easy to unit test. */
public class Greeter {

    private static final Gson GSON = new Gson();

    public String greet(String name) {
        String who = (name == null || name.isBlank()) ? "world" : name.trim();
        return "Hello, " + who + "!";
    }

    public String greetJson(String name) {
        return GSON.toJson(Map.of("message", greet(name)));
    }
}
