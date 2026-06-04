package Recursion.Random;
import java.util.Scanner;
class Flipgram {
    String word;
    // Parameterized constructor
    public Flipgram(String s) {
        word = s;
    }
    // Check if the word is a heterogram
    public boolean ishetero() {
        for (int i = 0; i < word.length() - 1; i++) {
            char ch = word.charAt(i);
            String rest = word.substring(i + 1);
            if (rest.indexOf(ch) >= 0)
                return false;   // repeated letter found
        }
        return true;            // no repetition ? heterogram
    }
    // Flip left and right halves of a non-heterogram word
    public String flip() {
        int len = word.length();
        if (len % 2 == 0) {
            // even length
            String left = word.substring(0, len / 2);
            String right = word.substring(len / 2);
            return right + left;
        } else {
            // odd length
            String left = word.substring(0, len / 2);
            String right = word.substring(len / 2 + 1);
            char mid = word.charAt(len / 2);
            return right + mid + left;
        }
    }
    // Display output
    public void display() {
        if (ishetero())
            System.out.println("HETEROGRAM");
        else
            System.out.println(flip().toUpperCase());
    }
    // Main function
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter the word: ");
        String w = in.next();

        Flipgram obj = new Flipgram(w);
        obj.display();
    }
}
