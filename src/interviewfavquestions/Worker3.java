package interviewfavquestions;

import java.util.Comparator;
import java.util.List;

public class Worker3 {

    // Renamed the record to avoid clashing with the outer class name
    public record Employee(String name, double salary, String department) {}

    public static void main(String[] args) {
        List<Employee> employees = List.of(
                new Employee("Alice", 75000, "IT"),
                new Employee("Bob", 95000, "Finance"),
                new Employee("Charlie", 85000, "IT"),
                new Employee("Diana", 110000, "HR"),
                new Employee("Eve", 60000, "Finance")
        );

        // Find the first 2 highest-paid employees
        List<Employee> top2Employees = employees.stream()
                .sorted(Comparator.comparingDouble(Employee::salary).reversed())
                .limit(2)
                .toList();

        top2Employees.forEach(System.out::println);
    }
}
