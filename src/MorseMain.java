

import java.util.Scanner;

public class MorseMain {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        String choice = " ";
        String letter = " ";

        System.out.println("Välkommen till programmet för att översätta bokstäver till morsekod eller tvärtom.");
        System.out.print("Ange om du vill gå från bokstav till morsekod (J/N): ");

        while (true) { // Felhantering genom att man inte får gå vidare utan korrekt val.
            choice = in.nextLine();

            if (choice.equalsIgnoreCase("J") ||
                    choice.equalsIgnoreCase("N")) {
                break;
            }

            System.out.println("Fel! Du måste skriva J eller N.");
        }

        if (choice.equalsIgnoreCase("J")) {

            System.out.print("Ange bokstav eller bokstäver:  ");

            try {
                letter = in.nextLine();
                System.out.println(MorseLogic.splitFunction(letter));
            } catch (IllegalArgumentException e) {
                System.out.println("Fel: " + e.getMessage());
            }
        } else {
            System.out.print("Ange morsekod: ");
            String morse = in.nextLine();
            System.out.println(MorseLogic.splitFunction(morse));
        }

        in.close();
    }
}



