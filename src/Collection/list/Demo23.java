package Collection.list;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Demo23 {
    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);

        Iterator<Integer> iterator = list.iterator();

        while (iterator.hasNext()) {
            Integer current = iterator.next();
            if (current == 40) { // Remove element by value (e.g., 40, which was at index 3)
                iterator.remove(); // Takes NO arguments; updates expectedModCount safely
            }
        }

        System.out.println(list); // Output: [10, 20, 30]
    }
}
