import java.util.Scanner;

class Chatbot {

    String getResponse(String input) {

        input = input.toLowerCase().trim();

        if (input.contains("hello") ||
            input.contains("hi") ||
            input.contains("hey")) {

            return "Hello! 👋 Nice to meet you. How can I help you?";
        }

        if (input.contains("java")) {
            return "Java is a popular object-oriented programming language.";
        }

        if (input.contains("oop")) {
            return "OOP means Object-Oriented Programming. It uses classes and objects.";
        }

        if (input.contains("dsa")) {
            return "DSA means Data Structures and Algorithms.";
        }

        if (input.contains("dbms")) {
            return "DBMS is used to store, organize and manage data efficiently.";
        }

        if (input.contains("internship")) {
            return "This chatbot is created as part of the CodeAlpha Java Internship.";
        }

        if (input.contains("who are you")) {
            return "I am a simple Java-based AI chatbot 🤖.";
        }

        if (input.contains("how are you")) {
            return "I'm doing great! Thanks for asking 😄";
        }

        if (input.contains("thank")) {
            return "You're welcome! 😊";
        }

        if (input.contains("help")) {
            return "Try asking me about Java, OOP, DSA, DBMS or the internship.";
        }

        if (input.equals("bye") ||
            input.equals("exit")) {

            return "Goodbye! Keep learning Java! 🚀";
        }

        return "I'm still learning 🤖. Try asking me about Java, OOP, DSA or DBMS.";
    }
}

public class Main {

    static void line() {
        System.out.println("============================================================");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Chatbot bot = new Chatbot();

        line();
        System.out.println("                 CODEALPHA AI CHATBOT");
        System.out.println("                    JAVA PROJECT");
        line();

        System.out.println();
        System.out.println("Bot: Hello! 👋 Welcome to my chatbot.");
        System.out.println("Bot: Type 'help' to see what I can answer.");
        System.out.println("Bot: Type 'bye' to exit.");

        line();

        while (true) {

            System.out.print("\nYou : ");
            String input = sc.nextLine();

            String response = bot.getResponse(input);

            System.out.println("Bot : " + response);

            if (input.equalsIgnoreCase("bye") ||
                input.equalsIgnoreCase("exit")) {
                break;
            }
        }

        line();
        System.out.println("              CHAT SESSION ENDED");
        line();

        sc.close();
    }
}