package Recursion.Random;
import java.util.*;

class BubbleSort {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("How many values do you want to enter? ");
        int n = sc.nextInt();

        int a[] = new int[n];
        System.out.println("Enter your values:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        System.out.print("Enter 1 for Ascending or 2 for Descending order: ");
        int choice = sc.nextInt();

        // Bubble Sort logic
        for (int k = 0; k < n - 1; k++) {
            for (int i = 0; i < n - k - 1; i++) {
                if ((choice == 1 && a[i] > a[i + 1]) || (choice == 2 && a[i] < a[i + 1])) {
                    int temp = a[i];
                    a[i] = a[i + 1];
                    a[i + 1] = temp;
                }
            }
        }

        System.out.println("\nArranged order:");
        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }
    }
}
