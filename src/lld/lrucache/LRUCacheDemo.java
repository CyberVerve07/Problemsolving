package lld.lrucache;

public class LRUCacheDemo {
    public static void main(String[] args) {
        LRUCache<Integer, String> cache = new LRUCache<>(2);

        cache.put(1, "A");
        cache.put(2, "B");
        System.out.println("Get 1: " + cache.get(1)); // 1 MRU ban gaya, 2 ab LRU hai

        cache.put(3, "C"); // capacity full -> 2 evict hoga
        System.out.println("Get 2: " + cache.get(2)); // null (evicted)
        System.out.println("Get 3: " + cache.get(3)); // C

        cache.put(1, "A-updated"); // existing key update
        System.out.println("Get 1: " + cache.get(1)); // A-updated
    }
}
