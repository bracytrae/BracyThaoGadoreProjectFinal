import java.util.ArrayList;
import java.util.HashMap;

public class ReportGenerator {
    private WordAnalyzer wordAnalyzer;
    private PatternDetector patternDetector;
    private String summary;

    public ReportGenerator(WordAnalyzer wordAnalyzer,
                           PatternDetector patternDetector) {
        this.wordAnalyzer = wordAnalyzer;
        this.patternDetector = patternDetector;
        summary = "";
    }
    public void generateReport() {
        int totalWords = wordAnalyzer.countWords();
        int uniqueWords = wordAnalyzer.countUniqueWords();
        int sentences = wordAnalyzer.countSentences();
        double average = wordAnalyzer.averageSentenceLength();

        StringBuilder report = new StringBuilder();
        report.append("\n=====================================\n");
        report.append("        WRITING PATTERN REPORT\n");
        report.append("=====================================\n");
        report.append("Total words: ").append(totalWords).append("\n");
        report.append("Unique words: ").append(uniqueWords).append("\n");
        report.append("Total sentences: ").append(sentences).append("\n");
        report.append(String.format(
                "Average sentence length: %.1f words%n", average));
        summary = report.toString();
    }
    public void displayResults() {
        if (summary.isEmpty()) {
            generateReport();
        }
        System.out.print(summary);
        System.out.println("\nMost frequent words:");
        wordAnalyzer.mostFrequentWords();

        System.out.println("\nAI-associated writing patterns:");
        displayCounts(patternDetector.getPatternCounts(), 10);

        System.out.println("\nRepeated two- and three-word phrases:");
        displayCounts(patternDetector.getRepeatedPhraseCounts(), 10);

        System.out.println("=====================================\n");
    }
    private void displayCounts(HashMap<String, Integer> counts, int limit) {
        if (counts.isEmpty()) {
            System.out.println("None found.");
            return;
        }

        ArrayList<String> keys = new ArrayList<String>(counts.keySet());
        keys.sort((first, second) -> {
            int byCount = Integer.compare(
                    counts.get(second), counts.get(first));
            return byCount != 0 ? byCount : first.compareTo(second);
        });

        int numberToShow = Math.min(limit, keys.size());
        for (int i = 0; i < numberToShow; i++) {
            String key = keys.get(i);
            System.out.println(key + ": " + counts.get(key));
        }
    }
}
