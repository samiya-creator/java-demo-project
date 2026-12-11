package dev.learnjava.oop;

public class Person {
    private final String name;
    public Person(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Name is required");
        this.name = name;
    }
    public String getName() { return name; }
    public String greet() { return "Hello, " + name; }
}
