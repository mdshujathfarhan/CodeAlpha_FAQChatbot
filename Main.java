import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Start the chatbot and load our FAQ data
        Chatbot chatbot = new Chatbot("data/faqs.txt");

        System.out.println("======================================");
        System.out.println("          🤖 FAQ CHATBOT");
        System.out.println("======================================");
        System.out.println("Hi! I'm your FAQ assistant.");
        System.out.println("Ask me a question or type 'help'.");
        System.out.println("Type 'exit' when you want to leave.");
        System.out.println("======================================");

        while (true) {

            System.out.print("\nYou: ");
            String userQuestion = scanner.nextLine().trim();

            // Exit the chatbot
            if (userQuestion.equalsIgnoreCase("exit")
                    || userQuestion.equalsIgnoreCase("bye")
                    || userQuestion.equalsIgnoreCase("goodbye")) {

                System.out.println("Bot: Goodbye! 👋 Have a great day!");
                break;
            }

            // Handle greetings
            if (isGreeting(userQuestion)) {
                System.out.println(
                        "Bot: Hello! 👋 How can I help you today?"
                );
                continue;
            }

            // Help command
            if (userQuestion.equalsIgnoreCase("help")) {

                System.out.println("Bot: You can ask me about:");
                System.out.println("     • Working hours");
                System.out.println("     • Company location");
                System.out.println("     • Services");
                System.out.println("     • Password problems");
                System.out.println("     • Account information");
                System.out.println("     • Internships");
                System.out.println("     • Customer support");

                continue;
            }

            // Simple conversation
            if (userQuestion.equalsIgnoreCase("how are you")) {

                System.out.println(
                        "Bot: I'm doing great! 😊 How can I help you?"
                );
                continue;
            }

            // Tell the user what the chatbot is
            if (userQuestion.equalsIgnoreCase("who are you")
                    || userQuestion.equalsIgnoreCase("what are you")) {

                System.out.println(
                        "Bot: I'm an FAQ chatbot built using Java and NLP."
                );
                continue;
            }

            // Ask the chatbot to find the best FAQ answer
            String answer = chatbot.getAnswer(userQuestion);

            System.out.println("Bot: " + answer);
        }

        scanner.close();
    }

    // Check whether the user is greeting the chatbot
    private static boolean isGreeting(String text) {

        String message = text.toLowerCase();

        return message.equals("hi")
                || message.equals("hello")
                || message.equals("hey")
                || message.equals("good morning")
                || message.equals("good afternoon")
                || message.equals("good evening");
    }
}