
package DA;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        String paragraph = """
            In the midst of chaos, there is also opportunity.
            Opportunity comes to those who prepare, think, and adapt.
            Chaos can reveal what order hides.
            """;

        int topK = 3; 
        // Step 1: Normalize text (lowercase, remove punctuation, split)
        String normalized = paragraph.toLowerCase().replaceAll("[^a-z]", " ");
        String[] words = normalized.trim().split("\\s+");

        // Step 2: Count word frequencies
        Map<String, Integer> freqMap = new HashMap<>();
        for (String w : words) {
            if (!w.isEmpty()) {
                freqMap.put(w, freqMap.getOrDefault(w, 0) + 1);
            }
        }

        // Step 3: Alphabetical order (by keys)
        System.out.println(" Word Frequencies (Alphabetical) ");
        List<String> keys = new ArrayList<>(freqMap.keySet());
        Collections.sort(keys); 
        for (String key : keys) {
            System.out.printf("%-12s - %d%n", key, freqMap.get(key));
        }

        // Step 4: Top-k most frequent (manual sort by count desc, then alpha)
        System.out.println("\nTop " + topK + " Most Frequent Words ");
        List<Map.Entry<String, Integer>> entries = new ArrayList<>(freqMap.entrySet());


        for (int i = 0; i < entries.size() - 1; i++) {
            for (int j = i + 1; j < entries.size(); j++) {
                Map.Entry<String, Integer> e1 = entries.get(i);
                Map.Entry<String, Integer> e2 = entries.get(j);

                if (e1.getValue() < e2.getValue() ||
                   (e1.getValue().equals(e2.getValue()) && e1.getKey().compareTo(e2.getKey()) > 0)) {
                    entries.set(i, e2);
                    entries.set(j, e1);
                }
            }
        }

        for (int i = 0; i < Math.min(topK, entries.size()); i++) {
            Map.Entry<String, Integer> e = entries.get(i);
            System.out.printf("%-12s - %d%n", e.getKey(), e.getValue());
        }
    }
}