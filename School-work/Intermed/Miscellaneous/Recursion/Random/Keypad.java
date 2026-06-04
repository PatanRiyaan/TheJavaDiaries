package Recursion.Random;
import java.util.Scanner;
class Keypad {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the word: ");
        String word = in.next().toUpperCase();
        int count = 0;
        // Validate: Only letters allowed
        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
            if (!Character.isLetter(ch)) {
                System.out.println("INVALID ENTRY");
                return;
            }
            // Classic mobile keypad groupings
            if ("ABC".indexOf(ch) >= 0)
                count += (ch - 'A') + 1;  // A=1, B=2, C=3
            else if ("DEF".indexOf(ch) >= 0)
                count += (ch - 'D') + 1;  // D=1, E=2, F=3
            else if ("GHI".indexOf(ch) >= 0)
                count += (ch - 'G') + 1;
            else if ("JKL".indexOf(ch) >= 0)
                count += (ch - 'J') + 1;
            else if ("MNO".indexOf(ch) >= 0)
                count += (ch - 'M') + 1;
            else if ("PQRS".indexOf(ch) >= 0)
                count += (ch - 'P') + 1;  // P=1, Q=2, R=3, S=4
            else if ("TUV".indexOf(ch) >= 0)
                count += (ch - 'T') + 1;
            else if ("WXYZ".indexOf(ch) >= 0)
                count += (ch - 'W') + 1;
        }
        System.out.println("Number of keystrokes = " + count);
    }
}