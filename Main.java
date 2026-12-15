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
The Main Class displays a menu, handles user input, loads the file,
and initializes the other classes.

 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        FileManager fileManager = new FileManager();

        System.out.print("AI Writing Pattern Detector\n");
        System.out.print("Enter text file name: ");

        if (!scanner.hasNextLine()) {
            scanner.close();
            return;
        }
        String fileName = scanner.nextLine();

        if (!fileManager.readFile(fileName)) {
            scanner.close();
            return;
        }

        fileManager.splitSentences();
        WordAnalyzer wordAnalyzer = new WordAnalyzer(fileManager.getSentences());
        PatternDetector patternDetector = new PatternDetector(fileManager.getText());
        ReportGenerator reportGenerator = new ReportGenerator(wordAnalyzer, patternDetector);

        int choice = 0;
        while (choice != 8) {

            System.out.println("\nMAIN MENU");
            System.out.println("1. Count total words");
            System.out.println("2. Count unique words");
            System.out.println("3. Display most frequent words");
            System.out.println("4. Search for a word");
            System.out.println("5. Display sentence statistics");
            System.out.println("6. Detect AI patterns and repeated phrases");
            System.out.println("7. Display final report");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");
            scanner.hasNextLine();

            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Invalid choice. Try again.");
                continue;
            }

            if (choice == 1) {
                System.out.println("Total words: " + wordAnalyzer.countWords());

            } else if (choice == 2) {
                System.out.println("Unique words: " + wordAnalyzer.countUniqueWords());

            } else if (choice == 3) {
                wordAnalyzer.mostFrequentWords();

            } else if (choice == 4) {
                System.out.print("Enter a word to search: ");
                scanner.nextLine();
                String word = scanner.nextLine();

                System.out.println("Occurrences: " + wordAnalyzer.searchWord(word));

            } else if (choice == 5) {
                System.out.println("Total sentences: " + wordAnalyzer.countSentences());
                System.out.println("Average sentence length: " + wordAnalyzer.averageSentenceLength());

            } else if (choice == 6) {
                patternDetector.detectAIPatterns();
                patternDetector.findRepeatedPhrases();

            } else if (choice == 7) {
                reportGenerator.generateReport();
                reportGenerator.displayResults();

            } else if (choice == 8) {
                System.out.println("Exiting program.");

            } else {
                System.out.println("Invalid choice. Try again.");
            }
        }

        scanner.close();
    }
}