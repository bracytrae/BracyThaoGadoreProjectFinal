package src;
/*
 * I certify that this disclosure about my submitted Java code is accurate.
 * Signed: Temesgen Gadore
 * Date: 12/14/2026
 */
/**
 * @author Temesgen Gadore
 * Date: 12/14/2026
 * Class: CSS405
 * Assignment: Group Project - AI Writing Pattern Detector
 * File Name: PatternDetector.java
 * Description: Checks the text for selected AI-associated writing phrases and counts each
 * match. It also finds repeated two-word and three-word phrases using
 * an ArrayList and HashMaps.
 *
 * References:
 * CSS 405 textbook (zyBooks): https://learn.zybooks.com/
 * CSS 405 course notes (MyCourses): https://mycourses.csp.edu/d2l/home/49303
 */

import java.util.ArrayList;
import java.util.HashMap;

public class PatternDetector {
    private String text;
    private ArrayList<String> aiPatterns;
    public PatternDetector(String text) {
        this.text = text == null ? "" : text;
        aiPatterns = new ArrayList<String>();

        aiPatterns.add("in conclusion");
        aiPatterns.add("in summary");
        aiPatterns.add("furthermore");
        aiPatterns.add("moreover");
        aiPatterns.add("additionally");
        aiPatterns.add("it is important to note");
        aiPatterns.add("plays a crucial role");
        aiPatterns.add("delve into");
    }
    public PatternDetector() {
        this("");
    }

    public void setText(String text) {
        this.text = text == null ? "" : text;
    }
    public void detectAIPatterns() {
        HashMap<String, Integer> found = detectPatterns(text);
        System.out.println("\nAI-associated writing patterns:");

        if (found.isEmpty()) {
            System.out.println("No selected patterns found.");
        } else {
            for (String pattern : aiPatterns) {
                if (found.containsKey(pattern)) {
                    System.out.println(pattern + ": " + found.get(pattern));
                }
            }
        }
    }
    public HashMap<String, Integer> detectPatterns(String input) {
        HashMap<String, Integer> found = new HashMap<String, Integer>();
        if (input == null || input.trim().isEmpty()) {
            return found;
        }
        String[] sentences = input.split("[.!?]+");
        for (String sentence : sentences) {
            String[] words = getWords(sentence);

            for (String pattern : aiPatterns) {
                String[] phraseWords = pattern.split(" ");
                for (int i = 0; i <= words.length - phraseWords.length; i++) {
                    boolean match = true;
                    for (int j = 0; j < phraseWords.length; j++) {
                        if (!words[i + j].equals(phraseWords[j])) {
                            match = false;
                            break;
                        }
                    }
                    if (match) {
                        int previous = found.getOrDefault(pattern, 0);
                        found.put(pattern, previous + 1);
                    }
                }
            }
        }
        return found;
    }
    public void findRepeatedPhrases() {
        HashMap<String, Integer> repeated = findRepeatedPhrases(text);
        System.out.println("\nRepeated two- and three-word phrases:");

        if (repeated.isEmpty()) {
            System.out.println("None found.");
            return;
        }

        ArrayList<String> phrases = new ArrayList<String>(repeated.keySet());
        phrases.sort((first, second) -> {
            int byCount = Integer.compare(
                    repeated.get(second), repeated.get(first));
            return byCount != 0 ? byCount : first.compareTo(second);
        });
        int limit = Math.min(10, phrases.size());
        for (int i = 0; i < limit; i++) {
            String phrase = phrases.get(i);
            System.out.println(phrase + ": " + repeated.get(phrase));
        }
    }
    public HashMap<String, Integer> findRepeatedPhrases(String input) {
        HashMap<String, Integer> counts = new HashMap<String, Integer>();
        HashMap<String, Integer> repeated = new HashMap<String, Integer>();
        if (input == null || input.trim().isEmpty()) {
            return repeated;
        }

        String[] sentences = input.split("[.!?]+");
        for (String sentence : sentences) {
            String[] words = getWords(sentence);
            for (int size = 2; size <= 3; size++) {
                for (int i = 0; i <= words.length - size; i++) {
                    String phrase = words[i];
                    for (int j = 1; j < size; j++) {
                        phrase += " " + words[i + j];
                    }
                    counts.put(phrase, counts.getOrDefault(phrase, 0) + 1);
                }
            }
        }

        for (String phrase : counts.keySet()) {
            if (counts.get(phrase) >= 2) {
                repeated.put(phrase, counts.get(phrase));
            }
        }
        return repeated;
    }

    public HashMap<String, Integer> getPatternCounts() {
        return detectPatterns(text);
    }

    public HashMap<String, Integer> getRepeatedPhraseCounts() {
        return findRepeatedPhrases(text);
    }
    private String[] getWords(String input) {
        String cleaned = input.toLowerCase()
                .replaceAll("[^a-z0-9]+", " ").trim();
        if (cleaned.isEmpty()) {
            return new String[0];
        }
        return cleaned.split("\\s+");
    }
}
