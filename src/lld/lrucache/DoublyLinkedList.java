package lld.lrucache;

// Dummy head aur tail use karne se null checks hat jaate hain.
// Head ke paas Most Recently Used (MRU) aur tail ke paas Least Recently Used (LRU) node rehta hai.
class DoublyLinkedList<K, V> {
    private final Node<K, V> head;
    private final Node<K, V> tail;

    DoublyLinkedList() {
        head = new Node<>(null, null);
        tail = new Node<>(null, null);
        head.next = tail;
        tail.prev = head;
    }

    // Naya ya recently accessed node hamesha front (head ke baad) me aata hai
    void addFirst(Node<K, V> node) {
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
    }

    void remove(Node<K, V> node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    // Capacity full hone par tail ke just pehle wala (LRU) node hatao
    Node<K, V> removeLast() {
        if (tail.prev == head) {
            return null;
        }
        Node<K, V> lru = tail.prev;
        remove(lru);
        return lru;
    }
}
