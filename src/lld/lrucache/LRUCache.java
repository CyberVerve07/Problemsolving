package lld.lrucache;

import java.util.HashMap;
import java.util.Map;

// LRU Cache: HashMap (O(1) lookup) + DoublyLinkedList (O(1) order update & eviction)
public class LRUCache<K, V> {
    private final int capacity;
    private final Map<K, Node<K, V>> map;
    private final DoublyLinkedList<K, V> dll;

    public LRUCache(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be greater than 0");
        }
        this.capacity = capacity;
        this.map = new HashMap<>();
        this.dll = new DoublyLinkedList<>();
    }

    public V get(K key) {
        Node<K, V> node = map.get(key);
        if (node == null) {
            return null;
        }
        // Access hua hai, isliye isko front (MRU) par move karo
        dll.remove(node);
        dll.addFirst(node);
        return node.value;
    }

    public void put(K key, V value) {
        if (map.containsKey(key)) {
            Node<K, V> existing = map.get(key);
            existing.value = value;
            dll.remove(existing);
            dll.addFirst(existing);
            return;
        }

        if (map.size() == capacity) {
            Node<K, V> lru = dll.removeLast();
            if (lru != null) {
                map.remove(lru.key);
            }
        }

        Node<K, V> newNode = new Node<>(key, value);
        dll.addFirst(newNode);
        map.put(key, newNode);
    }
}
