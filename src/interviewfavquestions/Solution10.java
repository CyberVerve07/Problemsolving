package interviewfavquestions;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Solution10 {
    //We have a list of String find the longest substring of the list

    static void main(String[] args) {

        List<String>strings=new ArrayList<>(Arrays.asList("Radhe","Shree","JaiShreeRam"));

        strings.stream()
                .max(Comparator.comparing(ele->ele.length()))
                .ifPresent(System.out::println);

    }
}
