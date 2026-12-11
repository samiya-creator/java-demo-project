package dev.learnjava;

import java.util.Arrays;

public final class MethodsDemo {
    private MethodsDemo() {}
    public static void run() {
        BasicsDemo.heading("3. Methods, overloads, varargs and recursion");
        System.out.println("add(int,int): " + add(2, 3));
        System.out.println("add(double,double): " + add(2.5, 3.5));
        System.out.println("maximum: " + maximum(4, 9, 2, 7));
        System.out.println("factorial(5): " + factorial(5));
        System.out.println("args: " + Arrays.toString(new String[]{"one", "two"}));
    }
    static int add(int a, int b) { return a + b; }
    static double add(double a, double b) { return a + b; }
    static int maximum(int... values) {
        if (values.length == 0) throw new IllegalArgumentException("At least one value required");
        int max = values[0];
        for (int value : values) max = Math.max(max, value);
        return max;
    }
    static long factorial(int n) { return n <= 1 ? 1 : n * factorial(n - 1); }
}
