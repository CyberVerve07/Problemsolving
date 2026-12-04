package java8stream;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class Demo16 {
    //We have a list of String  and find the largest sub string
    static void main() {
        List<String> name= Arrays.asList("Aditya","AdityaGupta","AdityaMahjan");

        Optional<String> result = name.stream()
                .max(Comparator.comparing(ele -> ele.length()));
        System.out.println("Thr longestSubstring are"+result);


    }
}
