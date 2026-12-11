package dev.learnjava;

public final class NestedTypesDemo {
    private NestedTypesDemo() {}
    private static class StaticNested { String value() { return "static nested"; } }
    private class Inner { String value() { return "inner class"; } }
    public static void run() {
        BasicsDemo.heading("6. Nested, local and anonymous classes");
        System.out.println(new StaticNested().value());
        System.out.println(new NestedTypesDemo().new Inner().value());
        class Local { String value() { return "local class"; } }
        System.out.println(new Local().value());
        Runnable anonymous = new Runnable() {
            @Override public void run() { System.out.println("anonymous class implementation"); }
        };
        anonymous.run();
    }
}
