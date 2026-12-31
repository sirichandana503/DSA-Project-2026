
public class MessageProcessor {

    public static String processMessage(String message) {

        // Convert message into lowercase
        message = message.toLowerCase();

        // Remove special characters
        message = message.replaceAll("[^a-z0-9\\s]", "");

        // Remove extra spaces
        message = message.trim();

        return message;
    }

    public static String[] splitWords(String message) {

        return message.split("\\s+");
    }
}
