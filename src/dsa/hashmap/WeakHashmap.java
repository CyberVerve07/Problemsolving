package dsa.hashmap;

import Collection.Practice.User1;
import java.util.Map;
import java.util.WeakHashMap;

public class WeakHashmap {
    // Use 'public static void main(String[] args)' if not using Java 25+
    public static void main(String[] args) {
        System.out.println("Weak hashmap");

        // Map expects keys of type User1
        Map<User1, String> cache = new WeakHashMap<>();

        // Declare the variable as User1 (not User) so it matches the Map's key type
        User1 user = new User1();

        cache.put(user, "data");

        user = null; // Remove strong reference
        System.gc(); // Suggest garbage collection to clear the entry from WeakHashMap
    }
}
