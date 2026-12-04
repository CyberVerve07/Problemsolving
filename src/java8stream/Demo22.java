package java8stream; // Package names in Java cannot contain spaces

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class CountEmployees {
    private int id;
    private String name;
    private String department;
    private double salary;

    public CountEmployees(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public String getDepartment() {
        return department;
    }
}

public class Demo22 {
    public static void main(String[] args) {
        List<CountEmployees> employees = new ArrayList<>(Arrays.asList(
                new CountEmployees(101, "Aditya", "IT", 80000),
                new CountEmployees(102, "Priya", "HR", 65000),
                new CountEmployees(103, "Rahul", "IT", 90000),
                new CountEmployees(104, "Sneha", "Finance", 75000),
                new CountEmployees(105, "Vikram", "IT", 85000)
        ));

        // Count employees per department using Java 8 Streams
        Map<String, Long> employeeCountByDept = employees.stream()
                .collect(Collectors.groupingBy(CountEmployees::getDepartment, Collectors.counting()));

        // Print the result
        employeeCountByDept.forEach((department, count) -> System.out.println(department + ": " + count)
        );
    }
}
