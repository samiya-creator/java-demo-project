package dev.learnjava;

import java.util.Arrays;

public final class ArraysStringsDemo {
    private ArraysStringsDemo() {}
    public static void run() {
        BasicsDemo.heading("4. Arrays and strings");
        int[] numbers = {4, 1, 3};
        Arrays.sort(numbers);
        int[][] matrix = {{1, 2}, {3, 4}};
        String text = "  Java Language  ";
        StringBuilder builder = new StringBuilder("Hello");
        builder.append(", ").append("IDE").append('!');
        String block = """
                Text blocks preserve
                line breaks and indentation.
                """;
        System.out.println(Arrays.toString(numbers));
        System.out.println("matrix[1][0]=" + matrix[1][0]);
        System.out.println(text.strip().toUpperCase());
        System.out.println(builder);
        System.out.println(block);
    }
}
