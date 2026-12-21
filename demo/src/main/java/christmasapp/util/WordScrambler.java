package christmasapp.util;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class WordScrambler {

    private WordScrambler() {}

    public static String scramble(String word) {
        List <Character> letters = new ArrayList<>();
        for (char c : word.toCharArray()) {
            letters.add(c);
        }
        Collections.shuffle(letters);
        StringBuilder sb = new StringBuilder();
        letters.forEach(sb::append);
        return sb.toString().toUpperCase();
    }
    
}
