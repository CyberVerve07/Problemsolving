package interviewfavquestions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Solution11 {
    static void main() {
        // Find the first employee whose salary is greater than 50k

        List<Worker2> list = new ArrayList<>(Arrays.asList(
                new Worker2("Aditya", 200000, 105, "Software Engineer"),
                new Worker2("Rohan", 55000, 106, "Backend Developer"),
                new Worker2("Priya", 72000, 107, "Senior Engineer"),
                new Worker2("Neha", 45000, 108, "QA Engineer"),
                new Worker2("Vikram", 95000, 109, "Tech Lead")
        ));

        // TODO: implement logic here

         list.stream()
                 .filter(emp->emp.getSalary()>50000)
                 .findFirst()
                 .ifPresent(System.out::println);
    }
}

