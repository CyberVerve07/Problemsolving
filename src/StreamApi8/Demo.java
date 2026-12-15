package StreamApi8;

import java.util.*;

public class Demo {
    public static void main(String[] args) {
        List<Employee> employees = new ArrayList<>(Arrays.asList(
                new Employee("Aditya", 101, 85000, "It"),
                new Employee("Prachi", 102, 45000, "HR"),
                new Employee("Kartik", 109, 32000, "Bank"),
                new Employee("Aryan", 108, 75000, "Police_Defence"),
                new Employee("Kritika", 203, 42000, "It"),
                new Employee("Anshish", 405, 23000, "It")
        ));

        Optional<Double> secondHighestSalary = employees.stream()
                .map(Employee::getSalary)          // 1. Extract just the salary (Double)
                .distinct()                        // 2. Remove duplicate salary amounts
                .sorted(Comparator.reverseOrder()) // 3. Sort from highest to lowest
                .skip(1)                           // 4. Skip the highest (85000)
                .findFirst();                      // 5. Pick the second highest (75000)

        secondHighestSalary.ifPresent(System.out::println); // Prints: 75000.0
    }
}
