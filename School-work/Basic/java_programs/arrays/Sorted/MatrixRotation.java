package arrays.Sorted;
import java.util.Scanner;

class MatrixRotation {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("IT'S A SQUARE MATRIX, SO");
        System.out.print("Enter the size of the matrix: ");
        int n = sc.nextInt();

        if (n <= 1) {
            System.out.println("INVALID SIZE");
            return;
        }

        int[][] a = new int[n][n];
        System.out.println("Enter the elements of the matrix:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        System.out.println("\nORIGINAL MATRIX:");
        display(a, n);

        // 90° rotation
        int[][] r90 = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                r90[j][n - 1 - i] = a[i][j];
            }
        }

        // 180° rotation
        int[][] r180 = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                r180[n - 1 - i][n - 1 - j] = a[i][j];
            }
        }

        // 270° rotation
        int[][] r270 = new int[n][n];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                r270[n - 1 - j][i] = a[i][j];
            }
        }

        System.out.println("\n-----------------------------");
        System.out.println("MATRIX AFTER 90° ROTATION:");
        display(r90, n);

        System.out.println("\n-----------------------------");
        System.out.println("MATRIX AFTER 180° ROTATION:");
        display(r180, n);

        System.out.println("\n-----------------------------");
        System.out.println("MATRIX AFTER 270° ROTATION:");
        display(r270, n);
    }

    public static void display(int[][] mat, int n) {
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(mat[i][j] + "\t");
            }
            System.out.println();
        }
    }
}
