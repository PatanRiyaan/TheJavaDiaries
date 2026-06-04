package arrays.Sorted;

import java.util.Scanner;

class Symmetric {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("M = ");
        int M = sc.nextInt();

        // Check for valid range
        if (M < 3 || M > 9) {
            System.out.println("SIZE IS OUT OF RANGE.");
            return;
        }

        int[][] A = new int[M][M];

        System.out.println("Enter elements of the matrix:");
        for (int i = 0; i < M; i++) {
            for (int j = 0; j < M; j++) {
                A[i][j] = sc.nextInt();
            }
        }

        int leftSum = 0, rightSum = 0;
        boolean isSymmetric = true;

        System.out.println("ORIGINAL MATRIX");
        for (int i = 0; i < M; i++) {
            for (int j = 0; j < M; j++) {
                System.out.print(A[i][j] + " ");
            }
            System.out.println();
        }

        // Check symmetry and compute diagonals
        for (int i = 0; i < M; i++) {
            for (int j = 0; j < M; j++) {
                if (A[i][j] != A[j][i]) {
                    isSymmetric = false;
                }
            }
            leftSum += A[i][i];
            rightSum += A[i][M - i - 1];
        }

        if (isSymmetric)
            System.out.println("THE GIVEN MATRIX IS SYMMETRIC.");
        else
            System.out.println("THE GIVEN MATRIX IS NOT SYMMETRIC.");

        System.out.println("THE SUM OF THE LEFT DIAGONAL = " + leftSum);
        System.out.println("THE SUM OF THE RIGHT DIAGONAL = " + rightSum);
    }
}
