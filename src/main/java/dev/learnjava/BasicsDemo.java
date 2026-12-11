package dev.learnjava;

import java.math.BigDecimal;

public final class BasicsDemo {
    private BasicsDemo() {}
    public static void run() {
        heading("1. Syntax, variables and types");
        byte small = 7;
        int count = 42;
        long population = 8_000_000_000L;
        float ratio = 0.5f;
        double price = 19.99;
        char grade = 'A';
        boolean active = true;
        String message = "Java is strongly typed";
        var inferred = "Local variable type inference";
        int widened = small;             // widening conversion
        byte narrowed = (byte) count;    // explicit narrowing conversion
        System.out.printf("%d %d %d %.1f %.2f %s %s%n", small, widened, narrowed, ratio, price, grade, active);
        System.out.println(message + " | " + inferred + " | " + population);
        System.out.println("Exact decimal arithmetic: " + new BigDecimal("0.1").add(new BigDecimal("0.2")));
        System.out.println("Integer division vs floating point: " + (5 / 2) + " vs " + (5 / 2.0));
    }
    static void heading(String title) { System.out.println("\n--- " + title + " ---"); }
}
