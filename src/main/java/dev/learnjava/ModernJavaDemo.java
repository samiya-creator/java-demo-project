package dev.learnjava;

public final class ModernJavaDemo {
    private ModernJavaDemo() {}
    enum Level {
        BEGINNER(1), INTERMEDIATE(2), ADVANCED(3);
        private final int rank;
        Level(int rank) { this.rank = rank; }
        int rank() { return rank; }
    }
    record User(String name, int age) {
        User {
            if (age < 0) throw new IllegalArgumentException("age cannot be negative");
        }
    }
    sealed interface Payment permits CardPayment, CashPayment {}
    record CardPayment(String lastFour) implements Payment {}
    record CashPayment(int amount) implements Payment {}

    static String describe(Payment payment) {
        return switch (payment) {
            case CardPayment card -> "Card ending " + card.lastFour();
            case CashPayment cash -> "Cash amount " + cash.amount();
        };
    }
    public static void run() {
        BasicsDemo.heading("13. Modern Java: enum, record, sealed types, pattern matching");
        User user = new User("Leah", 25);
        Object value = user;
        if (value instanceof User(var name, var age)) {
            System.out.println("record pattern: " + name + " / " + age);
        }
        System.out.println("switch pattern: " + describe(new CardPayment("1234")));
        System.out.println("enum rank: " + Level.ADVANCED.rank());
    }
}
