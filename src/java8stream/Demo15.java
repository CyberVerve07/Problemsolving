package java8.stream;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Demo15 {
    // We have a List of Strings and want to find the longest String
    public static void main(String[] args) {
        List<String> list = new ArrayList<>(
                Arrays.asList("Java", "Programming", "IsTOHard", "ButweAreDoingThisOnlyna")
        );

        String longest = list.stream()
                .max(Comparator.comparingInt(String::length))
                .orElse("");

        System.out.println("Longest string: " + longest);
    }
}
