package dev.learnjava;

public final class ControlFlowDemo {
    private ControlFlowDemo() {}
    public static void run() {
        BasicsDemo.heading("2. Control flow");
        int score = 82;
        if (score >= 90) System.out.println("grade: A");
        else if (score >= 80) System.out.println("grade: B");
        else System.out.println("grade: C or below");

        String day = "SATURDAY";
        switch (day) {
            case "SATURDAY", "SUNDAY" -> System.out.println("Weekend");
            default -> System.out.println("Weekday");
        }
        int total = 0;
        for (int i = 1; i <= 5; i++) total += i;
        int countdown = 3;
        while (countdown > 0) { System.out.print(countdown + " "); countdown--; }
        do { System.out.print("launch "); } while (false);
        System.out.println("sum=" + total);
        for (int n : new int[]{1, 2, 3, 4}) {
            if (n == 2) continue;
            if (n == 4) break;
            System.out.print(n + " ");
        }
        System.out.println();
    }
}
