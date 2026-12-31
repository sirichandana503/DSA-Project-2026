
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        WordFilter wordFilter = new WordFilter();
        SpamDetector spamDetector = new SpamDetector();
        RiskAnalyzer riskAnalyzer = new RiskAnalyzer();

        System.out.println("===== SAFECHAT MESSAGE MODERATION =====");

        System.out.print("Enter your message: ");
        String message = sc.nextLine();

        // Process the message
        String processedMessage =
                MessageProcessor.processMessage(message);

        // Split message into words
        String[] words =
                MessageProcessor.splitWords(processedMessage);

        // Check restricted words
        boolean restricted =
                wordFilter.containsRestrictedWord(words);

        // Check spam
        boolean spam =
                spamDetector.detectSpam(words);

        // Calculate risk values
        int[] riskValues = new int[words.length];

        String[] restrictedList = {
            "bad", "abuse", "hate", "stupid", "idiot"
        };

        for (int i = 0; i < words.length; i++) {

            for (String word : restrictedList) {

                if (words[i].equals(word)) {
                    riskValues[i] = 5;
                }
            }
        }

        if (spam && riskValues.length > 0) {
            riskValues[0] += 3;
        }

        // Calculate final risk score
        int score =
                riskAnalyzer.calculateRiskScore(riskValues);

        // Display results
        System.out.println("\n===== MODERATION RESULT =====");

        System.out.println("Processed Message: " + processedMessage);

        System.out.println("Restricted Word Found: " + restricted);

        System.out.println("Spam Detected: " + spam);

        System.out.println("Risk Score: " + score);

        System.out.println("Risk Level: " +
                riskAnalyzer.getRiskLevel(score));

        if (restricted) {
            System.out.println("Final Status: INAPPROPRIATE MESSAGE");
        }
        else if (spam) {
            System.out.println("Final Status: SPAM MESSAGE");
        }
        else {
            System.out.println("Final Status: SAFE MESSAGE");
        }

        sc.close();
    }
}
