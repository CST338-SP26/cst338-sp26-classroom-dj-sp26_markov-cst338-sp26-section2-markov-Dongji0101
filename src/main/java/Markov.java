import java.util.ArrayList;
import java.util.HashMap;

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
}