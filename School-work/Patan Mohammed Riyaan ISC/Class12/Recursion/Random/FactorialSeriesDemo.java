package Recursion.Random;
import java.util.Scanner;

// Super class Number (as given)
class Number {
    protected int n;

    public Number(int nn) {
        n = nn;
    }

    // Recursive factorial method
    public int factorial(int a) {
        if (a == 0 || a == 1)
            return 1;
        return a * factorial(a - 1);
    }

    public void display() {
        System.out.println("Value of n = " + n);
    }
}

// Subclass Series using inheritance
class Series extends Number {
    int sum;  // To store sum of factorial series

    // Parameterized constructor
    public Series(int nn) {
        super(nn);   // Initialize n in super class
        sum = 0;
    }

    // Method to calculate sum of series: 1! + 2! + ... + n!
    public void calSum() {
        sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += factorial(i);  // Reuse inherited factorial() method
        }
    }

    // Override display to show n and the sum
    public void display() {
        super.display();        // Display n from super class
        System.out.println("Sum of series (1! + 2! + ... + " + n + "!) = " + sum);
    }
}

// Driver class
public class FactorialSeriesDemo {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter the value of n: ");
        int n = Integer.parseInt(in.nextLine());

        if (n < 0) {
            System.out.println("Please enter a non-negative integer.");
        } else {
            Series obj = new Series(n);
            obj.calSum();
            obj.display();
        }

        in.close();
    }
}