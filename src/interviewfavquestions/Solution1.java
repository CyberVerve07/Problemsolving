package interviewfavquestions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Solution1 {
    static void main() {
        //Wap Give a list of integer, remove the duplicate values and sort them in and descending order :

        List<Integer> list= Arrays.asList(1,1,2,3,4,1,2,60,90,90,80);
        list.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .forEach(System.out::println);


    }
}
