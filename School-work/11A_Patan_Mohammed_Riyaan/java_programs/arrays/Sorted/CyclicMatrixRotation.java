package arrays.Sorted;
import java.util.Scanner;

class CyclicMatrixRotation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("It's a SQUARE MATRIX.");
        System.out.print("Enter the size of the matrix: ");
        int n = sc.nextInt();

        if (n < 2) {
            System.out.println("INVALID INPUT. Matrix size must be at least 2.");
            return;
        }

        int[][] a = new int[n][n];
        int[][] b = new int[n][n];

        System.out.println("Enter the elements of the matrix:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        System.out.println("\nOriginal Matrix:");
        displayMatrix(a);

        // --- Cyclic Rotation of Rows ---
        System.out.println("-----------------------------");
        System.out.println("Cyclic Rotation of Rows:");
        System.out.println("-----------------------------");

        for (int r = 0; r < n; r++) {
            // Rotate rows cyclically
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    b[i][j] = a[(i + 1) % n][j];
                }
            }

            // Copy back to a
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    a[i][j] = b[i][j];
                }
            }

            displayMatrix(a);
            System.out.println("-----------------------------");
        }

        // --- Cyclic Rotation of Columns ---
        System.out.println("Cyclic Rotation of Columns:");
        System.out.println("-----------------------------");

        for (int c = 0; c < n; c++) {
            // Rotate columns cyclically
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    b[i][j] = a[i][(j + 1) % n];
                }
            }

            // Copy back to a
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    a[i][j] = b[i][j];
                }
            }

            displayMatrix(a);
            System.out.println("-----------------------------");
        }
    }

    // Utility method to display a matrix
    public static void displayMatrix(int[][] m) {
        for (int[] row : m) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }
}
