


public class MorseLogic {

    static String[] alphabet = {
            "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M",
            "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z"
    };


    static String[] morseAlphabet = {
            ".-", "-...", "-.-.", "-..", ".", "..-.", "--.", "....", "..",
            ".---", "-.-", ".-..", "--", "-.", "---", ".--.", "--.-", ".-.",
            "...", "-", "..-", "...-", ".--", "-..-", "-.--", "--.."
    };

    static int indexOfLetter(String letter) {
        for (int i = 0; i < alphabet.length; i++) {
            if (alphabet[i].equalsIgnoreCase(letter)) {
                return i;
            }
        }
        return -1;
    }

    static int indexOfMorseCode(String morse) {
        for (int i = 0; i < morseAlphabet.length; i++) {
            if (morseAlphabet[i].equalsIgnoreCase(morse)) {
                return i;
            }
        }
        return -1;
    }
    static String splitFunction(String input) {
        int index = 0 ;
        StringBuilder result = new StringBuilder();

        if (input == null || input.trim().isEmpty()) {
            throw new IllegalArgumentException("Input får inte vara tom.");
        }

        if (input.contains(".") || input.contains("-")) {

            String[] morseParts = input.trim().split("\\s+");

            for (String part : morseParts) {
                index = indexOfMorseCode(part);

                if (index != -1) {
                    result.append(alphabet[index]);
                } else {
                    result.append("Detta är inte Morsekod. ");
                }
            }

        } else { // annars bokstäver

            input = input.toUpperCase();

            for (int i = 0; i < input.length(); i++) {
                String letter = String.valueOf(input.charAt(i));
                    index = indexOfLetter(letter);
                if (index != -1) {
                    result.append(morseAlphabet[index]).append(" ");
                } else {
                    result.append("Detta är inte en bokstav: " + index);
                }
            }
        }

        return result.toString().trim();
    }

}



