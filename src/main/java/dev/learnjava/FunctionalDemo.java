package dev.learnjava;

import java.util.Optional;
import java.util.function.*;

public final class FunctionalDemo {
    private FunctionalDemo() {}
    @FunctionalInterface interface Transformer { String apply(String input); }
    public static void run() {
        BasicsDemo.heading("9. Lambdas, method references and Optional");
        Transformer trim = value -> value.strip();
        Function<String, Integer> length = String::length;
        Predicate<Integer> isLong = n -> n > 4;
        Consumer<String> printer = System.out::println;
        Supplier<String> greeting = () -> "Hello from Supplier";
        String result = trim.apply("  lambda  ");
        System.out.println("length=" + length.apply(result) + ", long? " + isLong.test(result.length()));
        printer.accept(greeting.get());
        System.out.println(Optional.ofNullable(result).map(String::toUpperCase).orElse("EMPTY"));
    }
}
