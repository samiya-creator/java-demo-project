package dev.learnjava;

import java.io.BufferedReader;
import java.io.StringReader;
import java.io.IOException;

public final class ExceptionsDemo {
    private ExceptionsDemo() {}
    static class InvalidCodeException extends Exception {
        InvalidCodeException(String message) { super(message); }
    }
    static void validate(String code) throws InvalidCodeException {
        if (code == null || !code.matches("[A-Z]{3}")) throw new InvalidCodeException("Code must be 3 uppercase letters");
    }
    public static void run() {
        BasicsDemo.heading("11. Exceptions and try-with-resources");
        try {
            validate("java");
        } catch (InvalidCodeException exception) {
            System.out.println("Handled checked exception: " + exception.getMessage());
        } finally {
            System.out.println("finally always runs");
        }
        try (BufferedReader reader = new BufferedReader(new StringReader("resource closed automatically"))) {
            System.out.println(reader.readLine());
        } catch (IOException exception) {
            throw new RuntimeException(exception);
        }
        try {
            int ignored = Integer.parseInt("not-a-number");
        } catch (NumberFormatException exception) {
            System.out.println("Unchecked exception handled: " + exception.getClass().getSimpleName());
        }
    }
}
