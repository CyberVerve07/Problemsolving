package java8stream;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Demo4 {
    //We have a list of integer return the 2nd and 3rd element of the list and return the list
    public static void main(String[] args) {

        List<Integer>list= Arrays.asList(10,20,30,50,60,70,80);

        List<Integer> result = list.stream()
                .skip(1)
                .limit(2)
                .collect(Collectors.toList());
        System.out.println(result);
    }
}
