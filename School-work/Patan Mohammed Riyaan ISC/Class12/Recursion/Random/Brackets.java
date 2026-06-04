package Recursion.Random;
import java.util.Scanner;
class Brackets {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Sentence: ");
        String s = in.nextLine().trim();
        // Empty input check
        if (s.length() == 0) {
            System.out.println("INVALID INPUT");
            return;
        }
        // Check last character
        char last = s.charAt(s.length() - 1);
        if (last != '.' && last != '?' && last != '!') {
            System.out.println("INVALID INPUT");
            return;
        }
        // Remove terminator
        s = s.substring(0, s.length() - 1);
        // Validate characters
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (!Character.isLetter(ch) &&
                ch != ' ' &&
                "()[]{}".indexOf(ch) == -1) {
                System.out.println("INVALID INPUT");
                return;
            }
        }
        // Stack for brackets
        char stack[] = new char[s.length()];
        int indexStack[] = new int[s.length()];
        int top = -1;
        int maxDepth = 0;
        int errorIndex = -1;
        boolean errorFound = false;
        // Process characters
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            // Opening brackets
            if ("([{".indexOf(ch) >= 0) {
                stack[++top] = ch;
                indexStack[top] = i + 1; // store index (1-based)
                if (top + 1 > maxDepth)
                    maxDepth = top + 1;
            }
            // Closing brackets
            else if (")]}".indexOf(ch) >= 0) {
                if (top == -1) {
                    errorFound = true;
                    errorIndex = i + 1;
                    break;
                }
                char open = stack[top];
                boolean match =
                        (open == '(' && ch == ')') ||
                        (open == '[' && ch == ']') ||
                        (open == '{' && ch == '}');
                if (match) {
                    top--;
                } else {
                    errorFound = true;
                    errorIndex = i + 1;
                    break;
                }
            }
        }
        // Unmatched opening brackets
        if (!errorFound && top != -1) {
            errorFound = true;
            errorIndex = indexStack[0];  // first unmatched opening bracket
        }
        // Output results
        if (errorFound) {
            System.out.println("BALANCED: NO");
            System.out.println("ERROR AT INDEX: " + errorIndex);
        } else {
            System.out.println("BALANCED: YES");
            System.out.println("MAX DEPTH: " + maxDepth);
        }
    }
}
