package src;
/*
I certify that the Java code I am submitting is all my own work.
None of the code is copied from any source or any person.
I did not use AI to generate the code for my program.
Date: 12/15/2026

*/

/*
author Nou Chai Thao
Date: 12/15/2026
Class: CSS405
Assignment: Final Project - AI Pattern Detector

Description:
The FileManager class is responsible for reading and processing the
text file. It stores the file contents as a String and
separates the text into individual sentences. The sentences are stored
in a queue to maintain their original order. It also handles
file-not-found errors and provides methods for other classes to access
the complete text and sentence queue for further analysis.

 */

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;
import java.util.Queue;
import java.util.LinkedList;

public class FileManager {

    private String text;
    private Queue<String> sentences;

    // Constructor
    public FileManager() {
        text = "";
        sentences = new LinkedList<>();
    }

    // Read the text file
    public boolean readFile(String fileName) {

        try {
            File file = new File(fileName);
            Scanner reader = new Scanner(file);

            text = "";
            sentences.clear();

            while (reader.hasNextLine()) {
                text = text + reader.nextLine() + " ";
            }

            reader.close();

            System.out.println("File loaded successfully.");
            return true;

        } catch (FileNotFoundException e) {

            System.out.println("File not found.");
            return false;
        }
    }

    // Split the text into individual sentences
    public void splitSentences() {

        sentences.clear();

        String[] sentenceArray = text.split("[.!?]+");

        for (int i = 0; i < sentenceArray.length; i++) {
            String sentence = sentenceArray[i].trim();

            if (!sentence.isEmpty()) {
                sentences.add(sentence);
            }
        }
    }

    // Return the sentence queue
    public Queue<String> getSentences() {
        return new LinkedList<>(sentences);
    }

    // Return the entire text
    public String getText() {
        return text;
    }
}
