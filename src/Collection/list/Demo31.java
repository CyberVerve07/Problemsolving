package Collection.list;

import java.util.List;

public class Demo31 {
    public static void main(String[] args) {
        // Create an empty immutable list
        List<String> emptyList = List.of();

        // Create an immutable list with elements
        List<String> languages = List.of("Java", "Python", "Go");

        System.out.println(languages.get(0)); // Output: Java

        // Any structural modification throws UnsupportedOperationException
         languages.add("Rust");
        // languages.set(1, "C++");

        // Passing null throws NullPointerException
        // List<String> invalid = List.of("Java", null);
    }
}
