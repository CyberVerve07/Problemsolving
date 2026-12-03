package java8stream;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Demo10 {
    //Given a list of integer sort them and return in a form of desending order
    static void main() {

        List<Integer>list= Arrays.asList(10, 20, 30, 40, 50, 60, 70, 80, 90, 90, 80, 70, 50, 40, 30, 20, 40, 20, 10, 11);

        //So sort the list and return into desendding order

        List<Integer> result = list.stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .collect(Collectors.toList());

        IO.println(result);

    }

}
