package dev.learnjava.oop;

public interface Describable {
    String describe();
    default String category() { return "Describable object"; }
}
