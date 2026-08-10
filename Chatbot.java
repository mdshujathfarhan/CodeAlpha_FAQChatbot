import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Chatbot {

    private final List<FAQ> faqs = new ArrayList<>();

    public Chatbot(String filePath) {
        loadFAQs(filePath);
    }

    // Load FAQ questions and answers from the file
    private void loadFAQs(String filePath) {

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(filePath))) {

            String line;

            while ((line = reader.readLine()) != null) {

                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] parts = line.split("\\|", 2);

                if (parts.length == 2) {

                    String question = parts[0].trim();
                    String answer = parts[1].trim();

                    faqs.add(new FAQ(question, answer));
                }
            }

            System.out.println(
                    "Loaded " + faqs.size() + " FAQs successfully."
            );

        } catch (IOException e) {

            System.out.println("Could not load the FAQ file.");
        }
    }

    // Find the most similar FAQ
    public String getAnswer(String userQuestion) {

        String cleanedQuestion =
                TextProcessor.cleanText(userQuestion);

        if (cleanedQuestion.isEmpty()) {
            return "Please ask me a question.";
        }

        double bestScore = 0.0;
        FAQ bestFAQ = null;

        for (FAQ faq : faqs) {

            String cleanedFAQ =
                    TextProcessor.cleanText(
                            faq.getQuestion()
                    );

            double score =
                    calculateCosineSimilarity(
                            cleanedQuestion,
                            cleanedFAQ
                    );

            if (score > bestScore) {
                bestScore = score;
                bestFAQ = faq;
            }
        }

        // Only accept a sufficiently similar FAQ
        if (bestFAQ != null && bestScore >= 0.20) {
            return bestFAQ.getAnswer();
        }

        return "Sorry, I couldn't understand your question. " +
                "Try asking about our services, working hours, " +
                "support, location, password, or internships.";
    }

    // Calculate cosine similarity
    private double calculateCosineSimilarity(
            String firstQuestion,
            String secondQuestion) {

        String[] firstWords =
                firstQuestion.split("\\s+");

        String[] secondWords =
                secondQuestion.split("\\s+");

        Map<String, Integer> firstVector =
                createWordVector(firstWords);

        Map<String, Integer> secondVector =
                createWordVector(secondWords);

        Set<String> allWords = new HashSet<>();

        allWords.addAll(firstVector.keySet());
        allWords.addAll(secondVector.keySet());

        double dotProduct = 0.0;
        double firstLength = 0.0;
        double secondLength = 0.0;

        for (String word : allWords) {

            int firstValue =
                    firstVector.getOrDefault(word, 0);

            int secondValue =
                    secondVector.getOrDefault(word, 0);

            dotProduct +=
                    firstValue * secondValue;

            firstLength +=
                    firstValue * firstValue;

            secondLength +=
                    secondValue * secondValue;
        }

        if (firstLength == 0 ||
                secondLength == 0) {

            return 0.0;
        }

        return dotProduct /
                (Math.sqrt(firstLength)
                        * Math.sqrt(secondLength));
    }

    // Create word-frequency vector
    private Map<String, Integer> createWordVector(
            String[] words) {

        Map<String, Integer> wordVector =
                new HashMap<>();

        for (String word : words) {

            if (word.isEmpty()) {
                continue;
            }

            wordVector.put(
                    word,
                    wordVector.getOrDefault(word, 0) + 1
            );
        }

        return wordVector;
    }
}