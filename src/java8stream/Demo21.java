package java8stream;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Demo21 {
    //From a list of employee  calculate the frequency of each element
    static void main() {
        List<Integer>frequency= Arrays.asList(1,2,3,1,2,3,4,4,5,66,7,5,9,9,7,6,53,2,1,1,2,34,6,5,67,8,8,89);

        Map<Integer, Long> result = frequency.stream()
                .collect(Collectors.groupingBy(ele -> ele, Collectors.counting()));

        System.out.println(result);
    }
}
