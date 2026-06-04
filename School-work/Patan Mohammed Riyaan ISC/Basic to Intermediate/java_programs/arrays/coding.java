package java_programs.arrays;

import java.util.*;

public class coding {

    String wrd;
    int len;

    void accept() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a word:");
        wrd = sc.nextLine();
        len = wrd.length();
    }

    public void find() {
        int[] askii = new int[len];
        for (int i = 0; i < len; i++) {
            askii[i] = (int) wrd.charAt(i);  // Store ASCII values of each character
        }

        int gr = askii[0], sm = askii[0]; // Initialize with the first ASCII value
        for (int i = 1; i < len; i++) {
            if (askii[i] > gr) {
                gr = askii[i]; // Find the greatest ASCII value
            }
            if (askii[i] < sm) {
                sm = askii[i]; // Find the smallest ASCII value
            }
        }

        System.out.println("Highest ASCII value: " + gr);
        System.out.println("Lowest ASCII value: " + sm);
    }

    void show() {
        System.out.println("The word is: " + wrd);
        System.out.println("Character and ASCII value pairs:");
        for (int i = 0; i < len; i++) {
            System.out.println(wrd.charAt(i) + " -> " + (int) wrd.charAt(i));
        }
    }

    public static void main(String args[]) {
        coding ag = new coding();
        ag.accept();
        ag.find();
        ag.show();
    }
}
