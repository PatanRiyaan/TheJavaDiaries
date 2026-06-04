package Recursion;
import java.util.*;

public class TwinPrime {

    static boolean isPrimeNumber(int number) {
        if (number <= 1) return false;
        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) return false;
        }
        return true;
    }

    static void findTwinPrimes(int lower, int upper) {
        System.out.println("Twin primes between " + lower + " and " + upper + " are:");
        for (int i = lower; i <= upper - 2; i++) {
            if (isPrimeNumber(i) && isPrimeNumber(i + 2)) {
                System.out.println("(" + i + ", " + (i + 2) + ")");
            }
        }
    }

    public static void main(String[] args) {
        int lower = 1;
        int upper = 100;
        findTwinPrimes(lower, upper);
    }
}