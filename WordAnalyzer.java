import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Queue;

// this class counts words and sentences in the file.
public class WordAnalyzer {

    // the most frequent words option shows up to 10 words.
    private static final int DISPLAY_LIMIT = 10;

    // the HashMap uses each lowercase word as a key and its count as the value.
    // if "hello" shows up 3 times, the value for "hello" is 3.
    private final HashMap<String, Integer> wordFrequency = new HashMap<>();

    // save's the total word count (including repeats) and the number of sentences.
    private final int totalWords;
    private final int sentenceCount;

    // fileManager gives us a Queue of sentences. We go through it in order and leave the sentences in the queue.
    public WordAnalyzer(Queue<String> sentences) {
        sentenceCount = sentences.size();
        int wordsCounted = 0;

        for (String sentence : sentences) {
            
            // breaks each sentence into words so we can count them one at a time.
            for (String word : tokenize(sentence)) {

                // get's the word's current count, or start at 0 if it's new.
                wordFrequency.put(word, wordFrequency.getOrDefault(word, 0) + 1);

                // adds to the total every time we see a word, even if it's a repeat.
                wordsCounted++;
            }
        }

        totalWords = wordsCounted;
    }

    // give's back the total we saved when we counted the words.
    public int countWords() {
        return totalWords;
    }

    // each word has one key in the HashMap, so its size gives us the unique word count.
    public int countUniqueWords() {
        return wordFrequency.size();
    }

    // show's which words came up the most and how many times each one appeared.
    public void mostFrequentWords() {
        if (wordFrequency.isEmpty()) {
            System.out.println("No words found.");
            return;
        }

        // copies the words from the HashMap into an ArrayList so we can sort them and grab each word by its position when we print the results.
        ArrayList<String> words = new ArrayList<>(wordFrequency.keySet());
        words.sort((first, second) -> {

            // compares the second count to the first so bigger counts come first.
            int byFrequency = Integer.compare(
                    wordFrequency.get(second), wordFrequency.get(first));

            // if two words have the same count, puts them in alphabetical order.
            return byFrequency != 0 ? byFrequency : first.compareTo(second);
        });

        // prints up to 10 different words and their counts. If there are fewer than 10, it prints them all if it's not fewer than 10 it prints the first 10 with the highest word frequency.
        int limit = Math.min(DISPLAY_LIMIT, words.size());
        for (int i = 0; i < limit; i++) {
            String word = words.get(i);
            System.out.println(word + ": " + wordFrequency.get(word));
        }
    }

    // clean's up the search the same way we cleaned up the words from the file.
    public int searchWord(String input) {
        String[] words = tokenize(input);

        // looks up one word at a time and returns 0 if the search isn't one word
        // or if that word never showed up in the file.
        return words.length == 1 ? wordFrequency.getOrDefault(words[0], 0) : 0;
    }

    public int countSentences() {
        return sentenceCount;
    }

    // divide's the word count by the sentence count to get the average.
    // use's double to keep the decimal, and returns 0 if there are no sentences.
    public double averageSentenceLength() {
        return sentenceCount == 0 ? 0.0 : (double) totalWords / sentenceCount;
    }

    // break's the text into words the same way PatternDetector does.

    // the string array holds the words in the order they showed up.

    // clean's up the text and break's it into an array of words.

    private static String[] tokenize(String input) {

        // use's Locale.ROOT so lowercase conversion works the same
        // regardless of the computer's language settings.
        String cleaned = input.toLowerCase(Locale.ROOT)

                // replaces each group of characters outside a-z and 0-9 with a space.
                .replaceAll("[^a-z0-9]+", " ")

                // removes spaces from the beginning and end.
                .trim();

        // if nothing is left after cleanup, gives back an empty array.

        // otherwise, it splits the text wherever there's one or more spaces.
        return cleaned.isEmpty() ? new String[0] : cleaned.split("\\s+");
    }
}