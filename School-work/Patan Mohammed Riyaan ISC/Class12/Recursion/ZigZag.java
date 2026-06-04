package Recursion;

import java.util.Scanner;
class ZigZag {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("N = ");
        int n = in.nextInt();

        // Check for valid size
        if (n < 3 || n > 9) {
            System.out.println("INVALID INPUT");
            return;
        }

        int a[] = new int[n];
        System.out.println("Array Elements:");
        for (int i = 0; i < n; i++) {
            a[i] = in.nextInt();
            if (a[i] < 0) {
                System.out.println("INVALID INPUT");
                return;
            }
        }

        // Display original array
        System.out.print("Original Array: ");
        for (int i = 0; i < n; i++)
            System.out.print(a[i] + " ");

        // Zig-Zag rearrangement
        boolean flag = true;
        for (int i = 0; i < n - 1; i++) {
            if (flag) {
                if (a[i] > a[i + 1])
                    swap(a, i, i + 1);
            } else {
                if (a[i] < a[i + 1])
                    swap(a, i, i + 1);
            }
            flag = !flag;
        }

        // Display transformed array
        System.out.print("\nZig-Zag Array: ");
        for (int i = 0; i < n; i++)
            System.out.print(a[i] + " ");
        System.out.println();
    }

    public static void swap(int[] a, int i, int j) {
        int temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }
}
