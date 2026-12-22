package interviewfavquestions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Solution2 {
    //From a list of Integer find all the odd numbers and return their squares

    static void main() {

List<Integer>number=new ArrayList<>(Arrays.asList(1,2,3,4,5));


        List<Integer> result = number.stream()
                .filter(elm -> elm % 2 != 0)
                .map(ele -> ele * ele)
                .collect(Collectors.toList());
        System.out.println(result);
    }
}
