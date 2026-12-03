package java8stream;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Demo12 {
    //We have a list of Integer get 2nd and 3rd  element from it and return them the list
    static void main() {

        List<Integer>list= Arrays.asList(1,2,3,4,5);


         list.stream()
                 .skip(1)
                 .limit(2)
                 .collect(Collectors.toList())
                 .forEach(System.out::println);
    }
}
