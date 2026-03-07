import java.util.ArrayList;
import java.util.HashMap;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Markov {

    public static final String BEGINS_SENTENCE = "__$";
    public static final String PUNCTUATION_MARKS = ".!?$";

    private HashMap<String, ArrayList<String>> words;
    private String prevWord;

    public Markov() {
        words = new HashMap<>();
        words.put(BEGINS_SENTENCE, new ArrayList<>());
        prevWord = BEGINS_SENTENCE;
    }

    public HashMap<String, ArrayList<String>> getWords() {
        return words;
    }
        void addLine(String line) {
        if (line == null || line.length() == 0) {
            return;
        }

        String[] tokens = line.split("\\s+");
        for (String token : tokens) {
            if (token.length() > 0) {
                addWord(token);
            }
        }
    }

    void addWord(String word) {
        if (endsWithPunctuation(prevWord)) {
            words.get(BEGINS_SENTENCE).add(word);
        } else {
            if (!words.containsKey(prevWord)) {
                words.put(prevWord, new ArrayList<>());
            }
            words.get(prevWord).add(word);
        }

        prevWord = word;
    }
        public void addFromFile(String filename) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                addLine(line);
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + filename);
        }
    }

    public static boolean endsWithPunctuation(String word) {
        try {
            if (word == null || word.length() == 0) {
                return false;
            }

            char last = word.charAt(word.length() - 1);
            return PUNCTUATION_MARKS.indexOf(last) >= 0;

        } catch (Exception e) {
            System.out.println("Error checking punctuation for: " + word);
            return false;
        }
    }
    
}