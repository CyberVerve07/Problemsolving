package java8stream;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Demo1 {
    //Given a list of integer remove the duplicates and print them in sorted decending order

    public static void main(String[] args) {
        List<Integer>list= Arrays.asList(90,80,70,60,50,40,30,20,20,10,30,405,60,70,50,100,100,200,400,60,30);

          list.stream()
                  .distinct().sorted(Comparator.reverseOrder())
                  .forEach(System.out::println);

    }
}
