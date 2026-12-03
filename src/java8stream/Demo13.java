package java8stream;

import java.util.*;

public class Demo13 {
    // Find the Second highest number from the list
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>(Arrays.asList(10, 20, 60, 80, 90, 40, 30, 50, 60));

        Optional<Integer> result = list.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst();

        if (result.isPresent()) {
            System.out.println(result.get()); // Prints: 80
        } else {
            System.out.println("Result is not present");
        }
    }
}
