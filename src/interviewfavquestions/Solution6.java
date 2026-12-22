package interviewfavquestions;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Solution6 {
    //Find the Second highest number of a list

    static void main() {
        List<Integer>list=new ArrayList<>(Arrays.asList(1,2,34,9,8,5,6,7,8,9,10));

         list.stream()
                 .distinct()
                 .sorted(Comparator.reverseOrder())
                 .skip(1)
                 .findFirst()
                 .ifPresent(System.out::println);

    }
}
