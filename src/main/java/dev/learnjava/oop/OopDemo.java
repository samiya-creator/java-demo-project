package dev.learnjava.oop;

import dev.learnjava.BasicsDemo;

public final class OopDemo {
    private OopDemo() {}
    public static void run() {
        System.out.println("\n--- 5. Object-oriented programming ---");
        Person person = new Person("Asha");
        Person polymorphic = new Student("Ravi", 10);
        Describable contract = (Describable) polymorphic;
        System.out.println(person.greet());
        System.out.println(polymorphic.greet());
        System.out.println(contract.describe() + " | " + contract.category());
        Shape shape = new Circle(2);
        shape.printArea();
    }
}
