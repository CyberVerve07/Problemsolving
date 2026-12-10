package lld.lrucache;

// Doubly linked list node: key bhi store karte hain taaki eviction ke time
// map se O(1) me entry delete kar sakein.
class Node<K, V> {
    K key;
    V value;
    Node<K, V> prev;
    Node<K, V> next;

    Node(K key, V value) {
        this.key = key;
        this.value = value;
    }
}
