package memory;

import java.util.ArrayList;
import java.util.List;

public class WrapperclassesinJava {
    static void main() {
         int x=5;

        List<Integer>list=new ArrayList<>();
         list.add(1);
         list.add(2);
         list.add(3);
        System.out.println(list);

    }
}
//So wrapper"Wrapper classes are used to convert primitive types to objects.
// Java has 8 primitives, and for each there is a wrapper."
//"int -> Integer, long -> Long, double -> Double, boolean -> Boolean, char -> Character, etc."
//"We need wrappers because Collections like ArrayList, HashMap cannot store primitives,
// they need objects. So we use ArrayList<Integer> not ArrayList<int>."
