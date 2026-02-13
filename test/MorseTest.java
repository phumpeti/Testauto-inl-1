

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MorseTest {
    @Test
    void testOfFirstLetter() {
        int index = MorseLogic.indexOfLetter("A");
        assertEquals(".-", MorseLogic.morseAlphabet[index]);
    }
    @Test
    void testOfLastMorseCode() {
        int index = MorseLogic.indexOfMorseCode("--..");
        assertEquals("Z", MorseLogic.alphabet[index]);
    }
    @Test
    void testOfLetterIndex() {
        assertEquals(25, MorseLogic.indexOfLetter("Z")); // Eftersom index börjar på 0
    }
    @Test
    void testOfMorseLetterIndex() {
        assertEquals(0, MorseLogic.indexOfLetter("A"));
    }
    @Test
    void testOfWordHelloWorld() {
        assertEquals(".... . .-.. .-.. --- .-- --- .-. .-.. -..", MorseLogic.splitFunction("HELLOWORLD"));
    }
    @Test
    void testOfWordSatisfaction() { // Tar ett exempel som innehåller en massa andra bokstäver som inte finns i förra.
        assertEquals("SATISFACTION", MorseLogic.splitFunction("... .- - .. ... ..-. .- -.-. - .. --- -."));
    }
}