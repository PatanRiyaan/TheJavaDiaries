package Recursion.Random;
import java.util.Scanner;
public class PangramCheck {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a sentence:");
        String sentence = sc.nextLine().trim();
        // Check valid ending punctuation
        char last = sentence.charAt(sentence.length() - 1);
        if (last != '.' && last != '?' && last != '!') {
            System.out.println("INVALID INPUT");
            return;
        }
        // Remove ending punctuation
        sentence = sentence.substring(0, sentence.length() - 1).toLowerCase();
        boolean[] present = new boolean[26];
        // Mark letters present
        for (int i = 0; i < sentence.length(); i++) {
            char ch = sentence.charAt(i);
            if (ch >= 'a' && ch <= 'z') {
                present[ch - 'a'] = true;
            }
        }
        // Find missing letters
        StringBuilder missing = new StringBuilder();
        int countMissing = 0;
        for (int i = 0; i < 26; i++) {
            if (!present[i]) {
                missing.append((char)('a' + i)).append(" ");
                countMissing++;
            }
        }
        // Output based on number of missing letters
        if (countMissing == 0) {
            System.out.println("IT IS A PANGRAM");
        } else if (countMissing == 1) {
            System.out.println("PANGRAMMATIC LIPOGRAM");
            System.out.println("Missing: " + missing.toString().trim());
        } else {
            System.out.println("NEITHER");
            System.out.println(missing.toString().trim());
        }
    }
}

