
public class SpamDetector {

    public boolean detectSpam(String[] words) {

        int windowSize = 3;

        if (words.length < windowSize) {
            return false;
        }

        for (int i = 0; i <= words.length - windowSize; i++) {

            int count = 1;

            for (int j = i + 1; j < i + windowSize; j++) {

                if (words[i].equals(words[j])) {
                    count++;
                }
            }

            if (count == windowSize) {
                return true;
            }
        }

        return false;
    }
}
