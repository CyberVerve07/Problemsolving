package java8stream;

import loops.Code01;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Demo5 {
    //We have a list of integer and return the  2nd highest element of the list
    public static void main(String[] args) {

        List<Integer>list= Arrays.asList(10,20,30,40,50,60,70,80,90,10,20,30,40);

         list.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .limit(1)
                 .forEach(System.out::println);



    }
}
