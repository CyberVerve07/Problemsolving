package StreamApi8;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

public class Solution {
    //From a list of Integer find all the odd numbers and return their squares

    static void main() {

        List<Integer>list= Arrays.asList(1,2,3,4,5,6,7,8,9,10);

list.stream()
        .filter(num->num%2!=0)
        .map(num->num*num)
        .forEach(System.out::println);

    }

}
