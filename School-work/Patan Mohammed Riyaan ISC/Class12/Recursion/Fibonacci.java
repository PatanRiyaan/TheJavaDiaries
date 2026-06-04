package Recursion;
import java.util.*;
public class Fibonacci {
    int num;
    String str;
    // Recursive method to generate Fibonacci numbers
    int fibo(int n) {
        return (n <= 1) ? n : (fibo(n - 1) + fibo(n - 2));
    }
    // Recursive method to generate Fibonacci strings
    String fibos(int n) {
        if (n == 0)
            return "A";
        if (n == 1)
            return "B";
        else
            return fibos(n - 1) + fibos(n - 2);
    }
    // Method to display both numeric and string Fibonacci series
    void hex() {
        System.out.println("Fibonacci Number Series:");
        for (int i = 0; i < 10; i++)
            System.out.print(fibo(i) + "  ");
        System.out.println("\n");

        System.out.println("Fibonacci String Series:");
        for (int i = 0; i < 10; i++)
            System.out.print(fibos(i) + "  ");
        System.out.println();
    }
    // Main method
    public static void main(String args[]) {
        Fibonacci ob = new Fibonacci();
        ob.hex();
    }
}

