package java8stream;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class Demo7 {
    //Find the longest String of the List
    public static void main(String[] args) {

        List<String>name=Arrays.asList("Spring","Java","CoreJava","JavaCore","SpringBoot");

        Optional<String> result = name.stream()
                .max(Comparator.comparing(elem -> elem.length()));
        if (result.isPresent())

            System.out.println(result);
        {

        }
                ;


    }
}
