package StreamApi8;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class RemoveDuplicates {
    //We have a list of Integer remove the duplicates and sort oin descending order

    static void main() {

         List<Integer>list= Arrays.asList(1,2,3,4,5,6,7,8,9,10);

          list.stream()
                  .distinct()
                  .sorted(Comparator.reverseOrder())
                  .forEach(System.out::println);
    }
}
