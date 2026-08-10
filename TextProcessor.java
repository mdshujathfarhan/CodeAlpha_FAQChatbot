import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class TextProcessor {

    // Words that usually don't help us find the right FAQ
    private static final Set<String> STOP_WORDS = new HashSet<>(
            Arrays.asList(
                    "a", "an", "the",
                    "is", "are", "am", "was", "were",
                    "what", "where", "when", "how", "why",
                    "can", "could", "do", "does", "did",
                    "i", "me", "my", "you", "your",
                    "we", "our", "they", "their",
                    "to", "of", "for", "in", "on", "at",
                    "and", "or"
            )
    );

    public static String cleanText(String text) {

        // Convert everything to lowercase
        text = text.toLowerCase();

        // Remove punctuation
        text = text.replaceAll("[^a-zA-Z0-9\\s]", "");

        // Split the sentence into individual words
        String[] words = text.trim().split("\\s+");

        StringBuilder result = new StringBuilder();

        for (String word : words) {

            // Ignore common words
            if (STOP_WORDS.contains(word)) {
                continue;
            }

            // Make simple word variations easier to match
            word = normalizeWord(word);

            if (!word.isEmpty()) {
                result.append(word).append(" ");
            }
        }

        return result.toString().trim();
    }

    // Handle simple variations like working -> work
    private static String normalizeWord(String word) {

        if (word.length() > 5 && word.endsWith("ing")) {
            word = word.substring(0, word.length() - 3);
        }

        if (word.length() > 4 && word.endsWith("ed")) {
            word = word.substring(0, word.length() - 2);
        }

        if (word.length() > 3 && word.endsWith("s")) {
            word = word.substring(0, word.length() - 1);
        }

        return word;
    }
}