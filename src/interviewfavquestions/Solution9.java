package interviewfavquestions;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Solution9 {
    //We have a list of String find the longest sub String

    static void main() {

        List<String>string=new ArrayList<>(Arrays.asList("Java","Springcore","Microservicies","Docker","Core Java"));

           string.stream()
                   .max(Comparator.comparing(ele->ele.length()))
                   .ifPresent(System.out::println);

    }
}
