package java8stream;

import java.util.Arrays;
import java.util.List;

public class Demo2 {
    public static void main(String[] args) {
        //From a list of Integer find all the odd numbers and return the squares
        List<Integer>list= Arrays.asList(1,2,3,4,5);

        list.stream()
                .distinct()
                .filter(num->num%2!=0)
                .map(num->num*num)
                .forEach(System.out::println);
    }
}
