package interviewfavquestions;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Solution7 {
    //Write a code to find the second highest number
    static void main() {

        List<Integer>list=new ArrayList<>(Arrays.asList(1,2,3,4,5,6,7,8,99,8,76,5,4,3,2));

         list.stream()
                 .distinct()
                 .sorted(Comparator.reverseOrder())
                 .skip(1)
                 .findFirst()
                 .ifPresent(System.out::println);
    }
}
