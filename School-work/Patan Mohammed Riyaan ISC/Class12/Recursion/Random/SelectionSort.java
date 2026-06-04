package Recursion.Random;
import java.util.*;

class SelectionSort {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Input the size of the array: ");
        int n = sc.nextInt();

        int a[] = new int[n];
        System.out.println("Input the array elements:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        System.out.print("Enter 1 for Ascending or 2 for Descending order: ");
        int choice = sc.nextInt();

        // Selection Sort logic
        for (int i = 0; i < n - 1; i++) {
            int pos = i;

            for (int j = i + 1; j < n; j++) {
                if (choice == 1 && a[j] < a[pos]) {
                    pos = j; // For ascending
                } else if (choice == 2 && a[j] > a[pos]) {
                    pos = j; // For descending
                }
            }

            // Swap elements
            int temp = a[i];
            a[i] = a[pos];
            a[pos] = temp;
        }

        System.out.println("Arranged array:");
        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }
    }
}
