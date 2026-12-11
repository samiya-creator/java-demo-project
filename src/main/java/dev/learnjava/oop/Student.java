package dev.learnjava.oop;

public final class Student extends Person implements Describable {
    private final int gradeLevel;
    public Student(String name, int gradeLevel) {
        super(name);
        this.gradeLevel = gradeLevel;
    }
    @Override public String describe() { return getName() + " is in grade " + gradeLevel; }
    @Override public String greet() { return super.greet() + " (student)"; }
}
