package java8stream; // Package names cannot contain spaces or start with numbers

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Demo20 {
    // We have a list of employees and we need to sort the employees by their salary and name
    public static void main(String[] args) { // Added 'public' and 'String[] args'
        List<SortTheEmployess> employesses = new ArrayList<>(Arrays.asList(
                new SortTheEmployess(101, "Aditya", "IT", 80000),
                new SortTheEmployess(102, "Prachi", "Hr", 40000),
                new SortTheEmployess(104, "Anu", "HM", 56000),
                new SortTheEmployess(108, "Anish", "It", 54000),
                new SortTheEmployess(111, "Aryan", "Agni veer", 34000),
                new SortTheEmployess(112, "Moxie", "Ai/ML", 92000),
                new SortTheEmployess(113, "Ashish", "It", 82000)
        ));

        // Collected the stream into a List so it prints actual elements instead of a Stream object reference
        List<SortTheEmployess> sorted = employesses.stream()
                .sorted((emp1, emp2) -> { // Added closing parenthesis after emp2
                    if (emp1.getSalary() > emp2.getSalary()) {
                        return 1;
                    } else if (emp1.getSalary() < emp2.getSalary()) { // Fixed comparison condition
                        return -1;
                    } else {
                        return emp1.getName().compareTo(emp2.getName());
                    }
                }) // Added closing parenthesis for .sorted()
                .collect(Collectors.toList());

        System.out.println("The result is " + sorted);
    }
}
