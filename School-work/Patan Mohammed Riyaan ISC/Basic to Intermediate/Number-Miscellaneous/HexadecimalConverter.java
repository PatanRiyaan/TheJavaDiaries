package patan;

public class HexadecimalConverter {

    // Recursive method to convert a number to its hexadecimal equivalent
    public static void toHexadecimal(int num) {
        // Base case: when num is 0, stop the recursion
        if (num == 0) {
            return;
        }

        // Recursively divide the number by 16 and print the remainder
        toHexadecimal(num / 16);

        // Get the remainder and convert it to hexadecimal
        int remainder = num % 16;
        // Print the corresponding hexadecimal character
        if (remainder < 10) {
            System.out.print(remainder); // If remainder is less than 10, print as a digit
        } else {
            System.out.print((char) (remainder - 10 + 'A')); // If remainder is 10 or more, print A-F
        }
    }

    public static void main(String[] args) {
        int number = 2545; // Example number
        System.out.print("Hexadecimal equivalent of " + number + " is: ");
        
        // Handle case where number is 0 (special case)
        if (number == 0) {
            System.out.print("0");
        } else {
            toHexadecimal(number); // Call the recursive method
        }
    }
}
