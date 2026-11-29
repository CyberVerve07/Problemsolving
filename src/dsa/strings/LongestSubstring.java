package dsa.strings;

import java.util.HashSet;
import java.util.Set;

public class LongestSubstring {
    public static void main(String[] args) {
        String s = "Babcock";
        int result = lengthOfLongestSubstring(s);
        System.out.println(result); // Output: 3
    }

    public static int lengthOfLongestSubstring(String s) {
        int left = 0, max = 0;
        Set<Character> set = new HashSet<>();

        for (int right = 0; right < s.length(); right++) {
            while (set.contains(s.charAt(right))) {
                set.remove(s.charAt(left++));
            }
            set.add(s.charAt(right));
            max = Math.max(max, right - left + 1);
        }

        return max;
    }
}