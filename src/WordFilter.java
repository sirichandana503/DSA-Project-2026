
import java.util.HashSet;

public class WordFilter {

    private HashSet<String> restrictedWords;

    public WordFilter() {

        restrictedWords = new HashSet<>();

        restrictedWords.add("bad");
        restrictedWords.add("abuse");
        restrictedWords.add("hate");
        restrictedWords.add("stupid");
        restrictedWords.add("idiot");
    }

    public boolean containsRestrictedWord(String[] words) {

        for (String word : words) {

            if (restrictedWords.contains(word)) {

                return true;
            }
        }

        return false;
    }
}
