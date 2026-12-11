package dev.learnjava.oop;

public final class Circle extends Shape {
    private final double radius;
    public Circle(double radius) {
        if (radius < 0) throw new IllegalArgumentException("Radius cannot be negative");
        this.radius = radius;
    }
    @Override public double area() { return Math.PI * radius * radius; }
}
