package java8stream;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Demo6 {
    //We have a list of inter dived then into odd and even
    public static void main(String[] args) {
        List<Integer>list= Arrays.asList(1,2,3,4,5,6,7,8,9,10);

        Map<Boolean, List<Integer>> result = list.stream()
                .collect(Collectors.groupingBy(ele -> ele % 2 != 0));

        System.out.println("The odd numbers are "+result.get(true));
        System.out.println("The even numbers are "+result.get(false));
    }
}
