package java8stream;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Demo11 {
    //From a list of Integer find all the odd numbers and return their squares

    static void main() {
        List<Integer>list= Arrays.asList(1,2,3,4,5,6,7,8,9,10);

           list.stream()
                   .distinct()
                   .filter(ele->ele%2!=0)
                   .map(val->val*val)
                   .collect(Collectors.toList())
                   .forEach(System.out::println);

    }
}
