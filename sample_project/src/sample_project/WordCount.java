package sample_project;

import java.util.HashMap;
import java.util.Map;

public class WordCount {
    public static void main(String[] args) {
        String str = "Java is great and Java is powerful and Java is easy";

        // Split words by space
        String[] words = str.split("\\s+");

        // Create HashMap
        HashMap<String, Integer> wordCount = new HashMap<>();

        // Count words
        for (String word : words) {
            word = word.toLowerCase(); // optional: to ignore case
            wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
        }

        // Print repetitive words
        System.out.println("Repetitive words:");
        for (Map.Entry<String, Integer> entry : wordCount.entrySet()) {
            if (entry.getValue() > 1) {
                System.out.println(entry.getKey() + " → " + entry.getValue());
            }
        }
    }
}
