package Collection;

import java.util.LinkedHashMap;
import java.util.Map;

// Short LRU Cache using LinkedHashMap with accessOrder = true
public class LruWithLinkedHashMap<K, V> extends LinkedHashMap<K, V> {
    private final int capacity;

    public LruWithLinkedHashMap(int capacity) {
        // true -> order by last access instead of insertion order
        super(capacity, 0.75f, true);
        this.capacity = capacity;
    }

    @Override
    protected boolean removeEldestEntry(Map.Entry<K, V> eldest) {
        return size() > capacity;
    }

    public static void main(String[] args) {
        LruWithLinkedHashMap<Integer, String> cache = new LruWithLinkedHashMap<>(2);
        cache.put(1, "A");
        cache.put(2, "B");
        cache.get(1);      // 1 is now most recently used, 2 becomes LRU
        cache.put(3, "C"); // evicts 2
        System.out.println(cache); // {1=A, 3=C}
    }
}
