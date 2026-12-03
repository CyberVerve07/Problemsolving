package java8stream;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Demo14 {
    //We have a list of Integer divide into odd and even
    static void main() {

        List<Integer>list= Arrays.asList(10,15,20,30,40,50,60,70,80,90);

        Map<Boolean, List<Integer>> result = list.stream()
                .collect(Collectors.groupingBy(ele -> ele % 2 != 0));

        System.out.println("Even numbers are "+result.get(true));
        System.out.println("Odd numbers are:"+result.get(false));
                 
    }
}
