package arrays.Sorted;

import java.util.Scanner;

class MirrorImage {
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
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(a[i][j] + "\t");
            }
            System.out.println();
        }

        System.out.println("\n-----------------------------");
        System.out.println("MIRROR IMAGE OF THE MATRIX:");
        for (int i = 0; i < n; i++) {
            for (int j = n - 1; j >= 0; j--) {
                System.out.print(a[i][j] + "\t");
            }
            System.out.println();
        }

        sc.close();
    }
}
