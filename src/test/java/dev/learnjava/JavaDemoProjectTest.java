package dev.learnjava;

import dev.learnjava.oop.Circle;
import dev.learnjava.oop.Person;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class JavaDemoProjectTest {
    @Test
    void methodsAndRecursionWork() {
        assertEquals(5, MethodsDemo.add(2, 3));
        assertEquals(120, MethodsDemo.factorial(5));
        assertEquals(9, MethodsDemo.maximum(4, 9, 2));
    }

    @Test
    void encapsulationAndInheritanceWork() {
        Person person = new Person("Asha");
        assertEquals("Hello, Asha", person.greet());
    }

    @Test
    void circleCalculatesArea() {
        assertEquals(Math.PI * 4, new Circle(2).area(), 0.000001);
    }

    @Test
    void genericWildcardSumWorks() {
        assertEquals(6.0, GenericsDemo.sum(List.of(1, 2, 3)));
    }

    @Test
    void invalidPersonNameIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Person(" "));
    }
}
