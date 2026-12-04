package memory;

import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;

public class ReferenceDemo {
    public static void main(String[] args) {
        // 1. WeakReference
        Object weakTarget = new Object();
        WeakReference<Object> weakRef = new WeakReference<>(weakTarget);
        weakTarget = null; // Strong reference removed
        System.gc();       // Hint to GC
        System.out.println("Weak after GC: " + weakRef.get()); // Likely null

        // 2. SoftReference
        Object softTarget = new Object();
        SoftReference<Object> softRef = new SoftReference<>(softTarget);
        softTarget = null;
        System.gc();
        System.out.println("Soft after GC: " + softRef.get()); // Still alive unless heap is full
    }
}