package Collection;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

// Fail-fast (ArrayList throws CME on direct remove) vs Fail-safe/snapshot (CopyOnWriteArrayList)
public class FailFastVsFailSafeDemo {
    public static void main(String[] args) {
        // Safe removal from ArrayList using Iterator (or list.removeIf)
        List<String> names = new ArrayList<>(List.of("A", "B", "C"));
        Iterator<String> it = names.iterator();
        while (it.hasNext()) {
            if ("B".equals(it.next())) {
                it.remove(); // updates expectedModCount, no ConcurrentModificationException
            }
        }
        System.out.println("ArrayList after safe remove: " + names);

        // CopyOnWriteArrayList iterates over a snapshot (no exception, best for read-heavy lists)
        List<String> cowList = new CopyOnWriteArrayList<>(List.of("X", "Y"));
        for (String s : cowList) {
            if ("X".equals(s)) {
                cowList.add("Z"); // modifies new copy; current loop won't see "Z"
            }
        }
        System.out.println("CopyOnWriteArrayList after loop: " + cowList);
    }
}
