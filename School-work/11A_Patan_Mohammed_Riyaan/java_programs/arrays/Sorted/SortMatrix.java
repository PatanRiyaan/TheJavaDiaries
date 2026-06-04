package arrays.Sorted;

import java.util.Scanner;

class SortMatrix {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("M = ");
        int m = in.nextInt();
        System.out.print("N = ");
        int n = in.nextInt();

        // Validate matrix size
        if (m < 3 || m > 9 || n < 3 || n > 9) {
            System.out.println("MATRIX SIZE OUT OF RANGE");
            return;
        }

        int[][] a = new int[m][n];

        // Input matrix elements
        System.out.println("ENTER ELEMENTS OF MATRIX:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                a[i][j] = in.nextInt();
            }
        }

        // Display original matrix
        System.out.println("\nORIGINAL MATRIX:");
        displayMatrix(a, m, n);

        // Row-wise sorting (ascending order)
        for (int i = 0; i < m; i++) {
            for (int pass = 0; pass < n - 1; pass++) {
                for (int k = 0; k < n - 1 - pass; k++) {
                    if (a[i][k] > a[i][k + 1]) {
                        int temp = a[i][k];
                        a[i][k] = a[i][k + 1];
                        a[i][k + 1] = temp;
                    }
                }
            }
        }

        System.out.println("\nMATRIX AFTER SORTING EACH ROW (ASCENDING):");
        displayMatrix(a, m, n);

        // Column-wise sorting (ascending order)
        for (int j = 0; j < n; j++) {
            for (int pass = 0; pass < m - 1; pass++) {
                for (int i = 0; i < m - 1 - pass; i++) {
                    if (a[i][j] > a[i + 1][j]) {
                        int temp = a[i][j];
                        a[i][j] = a[i + 1][j];
                        a[i + 1][j] = temp;
                    }
                }
            }
        }

        System.out.println("\nMATRIX AFTER SORTING EACH COLUMN (ASCENDING):");
        displayMatrix(a, m, n);

        in.close();
    }

    // Method to display a matrix
    public static void displayMatrix(int[][] arr, int m, int n) {
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(arr[i][j] + "\t");
            }
            System.out.println();
        }
    }
}
