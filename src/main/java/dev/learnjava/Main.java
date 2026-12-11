package dev.learnjava;

import dev.learnjava.oop.OopDemo;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println("================================");
        System.out.println("        JAVA DEMO PROJECT       ");
        System.out.println("================================");
        BasicsDemo.run();
        ControlFlowDemo.run();
        MethodsDemo.run();
        ArraysStringsDemo.run();
        OopDemo.run();
        NestedTypesDemo.run();
        GenericsDemo.run();
        CollectionsDemo.run();
        FunctionalDemo.run();
        StreamsDemo.run();
        ExceptionsDemo.run();
        IoDemo.run();
        ModernJavaDemo.run();
        ReflectionDemo.run();
        ConcurrencyDemo.run();
        System.out.println("\nAll demos completed. Run `mvn test` to validate the test suite.");
    }
}
