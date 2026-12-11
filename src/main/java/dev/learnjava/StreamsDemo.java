package dev.learnjava;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public final class StreamsDemo {
    private StreamsDemo() {}
    record Employee(String name, String department, int salary) {}
    public static void run() {
        BasicsDemo.heading("10. Streams and collectors");
        List<Employee> staff = List.of(
                new Employee("Mina", "Engineering", 90000),
                new Employee("Dev", "Sales", 70000),
                new Employee("Noah", "Engineering", 105000));
        List<String> earners = staff.stream().filter(e -> e.salary() >= 80000)
                .sorted((a, b) -> Integer.compare(b.salary(), a.salary()))
                .map(Employee::name).toList();
        Map<String, List<Employee>> byDepartment = staff.stream()
                .collect(Collectors.groupingBy(Employee::department));
        int payroll = staff.stream().mapToInt(Employee::salary).sum();
        System.out.println("high earners=" + earners);
        System.out.println("departments=" + byDepartment.keySet());
        System.out.println("payroll=" + payroll);
        System.out.println("flatMap=" + List.of(List.of(1, 2), List.of(3)).stream().flatMap(List::stream).toList());
    }
}
