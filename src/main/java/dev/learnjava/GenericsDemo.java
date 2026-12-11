package dev.learnjava;

import java.util.ArrayList;
import java.util.List;

public final class GenericsDemo {
    private GenericsDemo() {}
    public static void run() {
        BasicsDemo.heading("7. Generics and wildcards");
        Box<String> box = new Box<>("type-safe value");
        System.out.println(box.get());
        List<Integer> integers = List.of(1, 2, 3);
        System.out.println("sum=" + sum(integers));
        List<Number> destination = new ArrayList<>();
        copyNumbers(integers, destination);
        System.out.println(destination);
    }
    static class Box<T> {
        private final T value;
        Box(T value) { this.value = value; }
        T get() { return value; }
    }
    static double sum(List<? extends Number> values) {
        return values.stream().mapToDouble(Number::doubleValue).sum();
    }
    static void copyNumbers(List<? extends Number> source, List<? super Number> target) {
        target.addAll(source);
    }
}
