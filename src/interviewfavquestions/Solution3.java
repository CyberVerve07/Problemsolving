package interviewfavquestions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Solution3 {

  //Find all the odd numbers and return their squares

    static void main() {

        List<Integer>list=new ArrayList<>(Arrays.asList(2,3,4,5,6,7,8,9,10,100));

         list.stream()
                 .filter(num->num%2!=0)
                 .map(num->num*num)
                 .collect(Collectors.toList())
                 .forEach(System.out::println);
    }


}
