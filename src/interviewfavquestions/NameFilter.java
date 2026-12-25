package interviewfavquestions;

import java.util.*;
import java.util.stream.Collectors;

public class NameFilter {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("Amit", "anita", "Rahul", "Arjun", "Priya");
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter starting character: ");
        char ch = sc.next().charAt(0);

        List<String> result = names.stream()
                .filter(name -> name.toLowerCase().startsWith(String.valueOf(ch).toLowerCase()))
                .collect(Collectors.toList());

        System.out.println(result);
    }
}