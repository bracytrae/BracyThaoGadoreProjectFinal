package src;
/* 
* I certify that the Java code I am submitting is all my own work. 
* None of the code is copied from any source or any person.  
* I did not use AI to generate the code for my program. 
* Signed: Trae Bracy
* Date: 09/08/2026 
*/ 

/*
* @author Trae Bracy 
*
* Date: 09/08/2026 
*
* Class: CSS405 
*
* Assignment: Group Project  
*
* File Name: WordAnalyzer.java 
*
* Description: The WordAnalyzer class analyzes the sentences from a text file that FileManager passes in through a queue. 
* The constructor goes through each sentence, converts it to lowercase, replaces punctuation and other characters outside a–z and 0–9 with spaces, 
* and splits the sentence into individual words. It counts every word occurrence and uses a HashMap to track how many times each distinct word appears. 
* The class provides methods to get the total word count, unique word count, sentence count, and average number of words per sentence. 
* It also lets the user look up a single word and displays up to ten of the most frequent words, breaking ties alphabetically.
* 
* 
* CSS 405 textbook (zyBooks): https://learn.zybooks.com/
* CSS 405 course notes (MyCourses): https://mycourses.csp.edu/d2l/home/49303
*/

import java.util.ArrayList; // imports the ArrayList Data Structure.
import java.util.HashMap;   // imports the HashMap Data Structure.
import java.util.Queue;     // imports the Queue Data Structure.

// counts words and sentences and finds the most common words.
public class WordAnalyzer {

    // the string is the word, the integer is how many times it appears in text.
    private HashMap<String, Integer> wordFrequency;

    // the private variable totalWords includes the count of total words which includes repeated words.
    // the private variable sentenceCount includes the number of sentences.
    private int totalWords;
    private int sentenceCount;

    // this constructor is what runs when Main creates a new WordAnalyzer.

    // it receives the sentences that FileManager separated from the "text-file" and added to a linked list.
    public WordAnalyzer(Queue<String> sentences) {

        // creates an empty HashMap to store the words and their frequencies.
        wordFrequency = new HashMap<>();

        // starts the total word count at 0, every word is counted, including repeated words.
        totalWords = 0;

        // the queue's size tells us how many sentences were passed in.
        sentenceCount = sentences.size();

        // go's through each sentence without removing it from the queue.
        for (String sentence : sentences) {

            // cleans up a "single" sentence and puts its individual words into an array.
            String[] words = splitIntoWords(sentence);

            // go's through the words in "the" sentence one at a time.
            for (String word : words) {

                // if a  word is already in the HashMap, it's count is increased by one.
                if (wordFrequency.containsKey(word)) {
                    int oldCount = wordFrequency.get(word);
                    wordFrequency.put(word, oldCount + 1);

                // if the word is not in the HashMap, it's added to the HashMap with a count of 1.
                } else {
                    wordFrequency.put(word, 1);
                }

                // every word is added to the total, including words that repeat.
                totalWords = totalWords + 1;
            }
        }
    }

    // returns the total word count and it is saved in the WordAnalyzer constructor where --> totalWords to start = 0.
    public int countWords() {
        return totalWords;
    }

    // returns the HashMap's size which is the number of total unique words or in other words, the number of distinct words that exist within the text.
    public int countUniqueWords() {
        return wordFrequency.size();
    }

    // returns the sentence count saved when the object was created.
    public int countSentences() {
        return sentenceCount;
    }

    // finds the average number of words per sentence which include a double data type.
    public double averageSentenceLength() {

        // handles the edge case of no sentences.
        if (sentenceCount == 0) {
            return 0.0;
        }

        // divides the total words by the total number of sentences.
        // making it a double keeps decimals, so 7 words / 2 sentences gives 3.5 for an avg.
        return (double) totalWords / sentenceCount;
    }

    // returns how many times a searched word appeared in the text file.
    public int searchWord(String input) {

        // input is what the user types into the console.
        
        // cleans up the input and puts it into an array of words.
        String[] words = splitIntoWords(input);

        // accepts only a single word so if the user types in more than one word or no word at all, it returns 0.
        if (words.length != 1) {
            return 0;
        }

        // makes a word variable so that position zero in the intialized array is the one word we want to look up.
        String word = words[0];

        // if the word is in the HashMap, it returns its saved count.
        if (wordFrequency.containsKey(word)) {
            return wordFrequency.get(word);
        }

        // if the word was not in the HashMap or in other words, not found, it returns 0.
        return 0;
    }

    // detects the most common words in the text file and prints them to the console.
    public void mostFrequentWords() {

        // if the HashMap is empty, the system prints a message that no words were found and returns to the main menu.
        if (wordFrequency.isEmpty()) {
            System.out.println("No words found.");
            return;
        }

        /*
         copies the words into a separate ArrayList and every iteration of the loop, 
         the word with the highest count is printed to the console 
         and removed from the ArrayList so it can't be picked again.
         */
        ArrayList<String> remainingWords = new ArrayList<>();

        // keySet() gives us the words in the HashMap, without their counts.
        for (String word : wordFrequency.keySet()) {
            remainingWords.add(word);
        }

        // show's every word if there are fewer than ten different words.
        int wordsToPrint = remainingWords.size();
        
        // if there are more than ten different words, it only shows the ten most commonly occurring words.
        if (wordsToPrint > 10) {
            wordsToPrint = 10;
        }

        // each iteration through the loop chooses and prints one word.
        for (int shown = 0; shown < wordsToPrint; shown++) {

            // starts by assuming the first remaining word is the best choice.
            
            // bestIndex stores that word's position in the list.
            int bestIndex = 0;

            // checks the other words to see whether any should come before it.
            for (int i = 1; i < remainingWords.size(); i++) {

                // compares the word we are checking with our best choice so far.
                String currentWord = remainingWords.get(i);
                String bestWord = remainingWords.get(bestIndex);

                // looks up how many times each of those two words appears.
                int currentCount = wordFrequency.get(currentWord);
                int bestCount = wordFrequency.get(bestWord);

                // a word with a higher count becomes the new best choice.
                if (currentCount > bestCount) {
                    bestIndex = i;
                } else if (currentCount == bestCount) {

                    // if their counts are equal, it uses alphabetical order to decide which word comes first
                    // compareTo() returns a negative number if currentWord comes before bestword
                    if (currentWord.compareTo(bestWord) < 0) {

                        // saves the current words position as the new best choice
                        bestIndex = i;
                    }
                }
            }

            // after checking the list, it prints the best word and its count.
            String word = remainingWords.get(bestIndex);
            System.out.println(word + ": " + wordFrequency.get(word));

            // removes it from our temporary list so it's not printed again.
            remainingWords.remove(bestIndex);
        }
    }

    
    private String[] splitIntoWords(String input) {

        String cleaned = input.toLowerCase();

        cleaned = cleaned.replaceAll("[^a-z0-9]+", " ");

        cleaned = cleaned.trim();

        if (cleaned.isEmpty()) {
            return new String[0];
        }

        return cleaned.split("\\s+");
    }
}