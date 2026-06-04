package Recursion;
import java.util.*;
/**
Write a program to display the twin prime numbers between two limits.
Accept two limits
Pn+1 - Pn = 2
 */
public class TwinPrimeRange {
    static int pr;
    static boolean isPrime(int n, int c) {
        if (n == 1 || pr == 1) {
            return c == 1;
        }

        if (pr % n == 0) {
            c++;
        }

        return isPrime(n - 1, c);
    }
    static boolean isPrimeNumber(int number) {
        pr = number;
        return isPrime(number - 1, 0);
    }
    static void findTwinPrimes(int lower, int upper) {
        System.out.println("Twin primes between " + lower + " and " + upper + " are:");
        for (int i = lower; i <= upper - 2; i++) {
            if (isPrimeNumber(i) && isPrimeNumber(i + 2)) {
                System.out.println("(" + i + ", " + (i + 2) + ")");
            }
        }
    }

    // Main method
    public static void main(String[] args) {
        int lower = 1;
        int upper = 100;

        findTwinPrimes(lower, upper);
    }
}

