package dsa.hashmap;

import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;

public class IdentityHashmap {
    static void main() {
        Map<String, Integer> map = new HashMap<>();
        Map<String,Integer>map1=new IdentityHashMap<>();
        String a = new String("hello");
        String b = new String("hello");
        map.put(a, 1);//in hashmap case size is one because key have the same hashcode
        map.put(b, 2);//and in the case of  the identity hashmap size is 2 because it calculates the == references


        String c=new String("Java");
        String d=new String("Java");
        map1.put(c,1);
        map1.put(d,2);
        System.out.println("In the case of hashmap the is size is :"+map.size()); // 2, because a != b by reference

        System.out.println("In the case of Identity hashmap:" + map1.size());
// In HashMap, size would be 1, because a.equals(b) is true
    }
}
