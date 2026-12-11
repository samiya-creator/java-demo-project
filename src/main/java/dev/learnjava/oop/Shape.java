package dev.learnjava.oop;

public abstract class Shape {
    public abstract double area();
    public void printArea() { System.out.printf("Area: %.2f%n", area()); }
}
