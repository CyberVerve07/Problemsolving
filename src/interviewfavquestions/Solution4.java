package interviewfavquestions;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Solution4 {
    static void main() {

        //we have a list of Integer find the 2nd and the 3rd element of the list

        List<Integer>list= new ArrayList<>(Arrays.asList(1,2,3,4,5,6,7,8,9,10));

        List<Integer> result = list.stream()
                .skip(1)
                .limit(2)
                .collect(Collectors.toList());
        System.out.println(result);

    }
}
