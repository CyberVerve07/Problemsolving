package java8stream;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Demo18 {
    public static void main(String[] args) {
        // Find the first employee whose salary is greater than 50k
        List<FirstEmployeeSalaryWith> employee = new ArrayList<>(Arrays.asList(
                new FirstEmployeeSalaryWith(101, "Aditya", "IT", 32000),
                new FirstEmployeeSalaryWith(102, "Priya", "HR", 48000),
                new FirstEmployeeSalaryWith(103, "Rohan", "Finance", 65000),
                new FirstEmployeeSalaryWith(104, "Sneha", "IT", 52000),
                new FirstEmployeeSalaryWith(105, "Vikram", "Sales", 75000),
                new FirstEmployeeSalaryWith(106, "Ananya", "Marketing", 45000)
        ));

        // TODO: Write your Java 8 Stream logic here


        Optional<FirstEmployeeSalaryWith> result = employee.stream()
                .filter(emp -> emp.getSalary() > 50000)
                .findFirst();
        if (result.isPresent()) {
            System.out.println("First employee with the highest salary is " + result);
        }

    }
}
