package Java8.codingpractice;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class Problem1 {
    static void main() {
        List<Integer> list = List.of(1,2,3,2,4,3,5);
        Set<Integer> seen = new HashSet<>();
        Set<Integer> duplicates = list.stream()
                .filter(n -> !seen.add(n)) // add returns false if already present
                .collect(Collectors.toSet());
        System.out.println(duplicates); // [2,3]
    }
}
