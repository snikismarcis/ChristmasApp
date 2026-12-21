package christmasapp.util;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;

import org.junit.jupiter.api.Test;

public class WordScramblerTest {
    private static String sorted(String s) {
        char[] c = s.toCharArray();
        Arrays.sort(c);
        return new String(c);
    }

    @Test
    void doesShuffle(){
        String s = WordScrambler.scramble("Eglīte");
        assertNotEquals("EGLĪTE", s);
    }

    @Test
    void keepsLetters(){
        String s = WordScrambler.scramble("Eglīte");
        assertEquals(sorted("EGLĪTE"), sorted(s));
    }
}
