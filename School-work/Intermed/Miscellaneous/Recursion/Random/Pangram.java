package Recursion.Random;

import java.util.Scanner;

class Pangram {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter the sentence: ");
        String s = in.nextLine();

        // Empty input check
        if (s.length() == 0) {
            System.out.println("INVALID INPUT");
            return;
        }

        // Check ending punctuation
        char last = s.charAt(s.length() - 1);
        if (".?!".indexOf(last) == -1) {
            System.out.println("INVALID INPUT");
            return;
        }

        // Validate characters (only letters and spaces allowed)
        for (int i = 0; i < s.length() - 1; i++) {
            char ch = s.charAt(i);
            if (!Character.isLetter(ch) && ch != ' ') {
                System.out.println("INVALID INPUT");
                return;
            }
        }

        // ------------ PANGRAM CHECK ------------
        boolean isPangram = true;

        for (char ch = 'a'; ch <= 'z'; ch++) {
            boolean found = false;

            for (int i = 0; i < s.length(); i++) {
                if (Character.toLowerCase(s.charAt(i)) == ch) {
                    found = true;
                    break;
                }
            }

            if (!found) {
                isPangram = false;
                break;
            }
        }

        if (isPangram)
            System.out.println("IT IS A PANGRAM");
        else
            System.out.println("IT IS NOT A PANGRAM");

        // ------------ LONGEST & SHORTEST WORDS ------------
        String longest = "";
        String shortest = "";
        String word = "";

        for (int i = 0; i < s.length() - 1; i++) {
            char ch = s.charAt(i);

            if (Character.isLetter(ch)) {
                word += ch;
            } else {  // space encountered
                if (word.length() > 0) {
                    if (longest.length() == 0 || word.length() > longest.length())
                        longest = new String(word);

                    if (shortest.length() == 0 || word.length() < shortest.length())
                        shortest = new String(word);
                }
                word = "";
            }
        }

        // Last word before punctuation
        if (word.length() > 0) {
            if (longest.length() == 0 || word.length() > longest.length())
                longest = new String(word);

            if (shortest.length() == 0 || word.length() < shortest.length())
                shortest = new String(word);
        }

        System.out.println("LONGEST WORD: " + longest);
        System.out.println("SHORTEST WORD: " + shortest);
    }
}
