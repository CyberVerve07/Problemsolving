package Collection.Map;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.HashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * ConcurrentModificationException (CME) Demo & Prevention Guide
 *
 * WHEN DOES IT OCCUR?
 * - When a fail-fast collection (ArrayList, HashMap, HashSet) is structurally modified
 *   (add, remove, clear) while being iterated over using an enhanced for-each loop or Iterator,
 *   without using the Iterator's own modification methods.
 * - Note: This happens even in single-threaded code; it does not require multiple threads.
 *
 * INTERNAL MECHANISM (Fail-Fast):
 * - Non-concurrent collections track structural changes via an internal `modCount` counter.
 * - When an Iterator is created, it snapshots `expectedModCount = modCount`.
 * - On every `next()` call, the Iterator runs `checkForComodification()`. If `modCount != expectedModCount`,
 *   it throws ConcurrentModificationException.
 *
 * CLASSIC INTERVIEW EDGE CASE:
 * - Removing the second-to-last element ("B" in ["A", "B", "C"]) does NOT throw CME.
 *   Shrinking the list size from 3 to 2 makes `cursor == size` (2 == 2), causing `hasNext()`
 *   to return false and exit the loop before `next()` is called again.
 */
public class ConcurrentModification {

    static void main() {

        // =========================================================================
        // 1. REPRODUCING THE EXCEPTION: Direct removal inside for-each loop
        // =========================================================================
        List<String> list = new ArrayList<>(List.of("A", "B", "C"));

        try {
            for (String s : list) {
                if (s.equals("A")) { // Removing "A" ensures next() runs on the subsequent iteration
                    list.remove(s);  // Modifies list.modCount directly, bypassing Iterator
                }
            }
        } catch (ConcurrentModificationException e) {
            System.out.println("Caught expected exception: " + e);
        }

        // =========================================================================
        // 2. PREVENTION METHODS (Lists & Maps)
        // =========================================================================

        // Method 1: Collection.removeIf() (Java 8+ - Cleanest and O(n) single-pass removal)
        List<String> list1 = new ArrayList<>(List.of("A", "B", "C"));
        list1.removeIf(s -> s.equals("A"));

        // Method 2: Explicit Iterator.remove() (Syncs expectedModCount with modCount)
        List<String> list2 = new ArrayList<>(List.of("A", "B", "C"));
        Iterator<String> iterator = list2.iterator();
        while (iterator.hasNext()) {
            if (iterator.next().equals("A")) {
                iterator.remove(); // Safe structural removal
            }
        }

        // Method 3: Reverse Indexed Loop (Avoids index shifting and bypasses Iterator)
        List<String> list3 = new ArrayList<>(List.of("A", "B", "C"));
        for (int i = list3.size() - 1; i >= 0; i--) {
            if (list3.get(i).equals("A")) {
                list3.remove(i);
            }
        }

        // Method 4: Map Entry Removal via entrySet().removeIf()
        Map<String, Integer> map = new HashMap<>(Map.of("A", 1, "B", 2, "C", 3));
        map.entrySet().removeIf(entry -> entry.getKey().equals("A"));

        // Method 5: Fail-Safe / Weakly Consistent Collections (For multi-threaded environments)
        // CopyOnWriteArrayList creates a fresh array snapshot on every write; iterators traverse
        // the immutable snapshot and never throw CME (writes are O(n), reads are lock-free).
        List<String> safeList = new CopyOnWriteArrayList<>(List.of("A", "B", "C"));
        for (String s : safeList) {
            if (s.equals("A")) {
                safeList.remove(s);
            }
        }

        // ConcurrentHashMap uses weakly consistent iterators (no CME thrown during concurrent updates)
        Map<String, Integer> safeMap = new ConcurrentHashMap<>(Map.of("A", 1, "B", 2));
        for (String key : safeMap.keySet()) {
            if (key.equals("A")) {
                safeMap.remove(key);
            }
        }
    }
}