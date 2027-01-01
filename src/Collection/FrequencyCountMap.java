package Collection;

import java.util.HashMap;
import java.util.Map;

// Count frequency of words/elements using Map.merge() - cleaner than if-else containsKey
public class FrequencyCountMap {
    public static void main(String[] args) {
        String[] words = {"java", "spring", "java", "kafka", "spring", "java"};
        Map<String, Integer> freq = new HashMap<>();

        for (String w : words) {
            freq.merge(w, 1, Integer::sum);
        }

        System.out.println("Frequencies: " + freq);

        // Find most frequent word
        String topWord = "";
        int maxCount = 0;
        for (Map.Entry<String, Integer> entry : freq.entrySet()) {
            if (entry.getValue() > maxCount) {
                maxCount = entry.getValue();
                topWord = entry.getKey();
            }
        }
        System.out.println("Most frequent: " + topWord + " (" + maxCount + ")");
    }
}
