package interviewfavquestions;

import java.util.Comparator;
import java.util.List;

public class Solution12 {
    // We have a list of employees; sort employees by salary and name

    public record Worker4(String name, double salary, String department) {
    }

    static void main() {

        List<Worker4> list = List.of(
                new Worker4("Aditya", 85000, "IT"),
                new Worker4("Rohan", 55000, "Backend"),
                new Worker4("Priya", 85000, "Engineering"),
                new Worker4("Neha", 45000, "QA"),
                new Worker4("Vikram", 120000, "Architecture"),
                new Worker4("Ananya", 72000, "Product"),
                new Worker4("Kabir", 55000, "Platform"),
                new Worker4("Meera", 95000, "Data"),
                new Worker4("Siddharth", 64000, "DevOps"),
                new Worker4("Pooja", 72000, "Security"),
                new Worker4("Arjun", 38000, "Support"),
                new Worker4("Kavya", 110000, "Engineering")
        );

        // TODO: implement sorting logic he
        List<Worker4> sorted = list.stream()
                .sorted(Comparator.comparingDouble(Worker4::salary)
                        .thenComparing(Worker4::name))
                .toList();

        
        sorted.forEach(System.out::println);

    }
}