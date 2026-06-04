package arrays.Sorted;

import java.util.Scanner;

class MatrixDiagonalDisplay {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of the square matrix: ");
        int n = sc.nextInt();

        if (n < 2) {
            System.out.println("INVALID INPUT. Matrix size must be at least 2.");
            return;
        }

        int[][] a = new int[n][n];

        System.out.println("Enter the elements of the matrix:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        System.out.println("\nOriginal Matrix:");
        displayMatrix(a);

        System.out.println("-----------------------------");
        System.out.println("Upper Principal Diagonal Elements:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (j > i)
                    System.out.print(a[i][j] + " ");
                else
                    System.out.print("  "); // leave space
            }
            System.out.println();
        }

        System.out.println("-----------------------------");
        System.out.println("Lower Principal Diagonal Elements:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i > j)
                    System.out.print(a[i][j] + " ");
                else
                    System.out.print("  "); // leave space
            }
            System.out.println();
        }

        System.out.println("-----------------------------");
    }

    // Utility method to display matrix neatly
    public static void displayMatrix(int[][] m) {
        for (int[] row : m) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }
}
