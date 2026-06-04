package arrays.Sorted;
import java.util.Scanner;

class DDASort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("M = ");
        int M = sc.nextInt();
        System.out.print("N = ");
        int N = sc.nextInt();

        if (M < 3 || M > 9 || N < 3 || N > 9) {
            System.out.println("INVALID MATRIX SIZE");
            return;
        }

        int[][] A = new int[M][N];
        System.out.println("ENTER ELEMENTS OF MATRIX:");
        for (int i = 0; i < M; i++) {
            for (int j = 0; j < N; j++) {
                A[i][j] = sc.nextInt();
            }
        }

        System.out.println("\nORIGINAL MATRIX:");
        display(A, M, N);

        // Sorting directly using DDA logic (no 1D array)
        for (int i = 0; i < M; i++) {
            for (int j = 0; j < N; j++) {
                for (int p = 0; p < M; p++) {
                    for (int q = 0; q < N; q++) {
                        if (A[i][j] < A[p][q]) {
                            int temp = A[i][j];
                            A[i][j] = A[p][q];
                            A[p][q] = temp;
                        }
                    }
                }
            }
        }

        System.out.println("\nSORTED MATRIX (ASCENDING ORDER):");
        display(A, M, N);
        sc.close();
    }

    public static void display(int[][] arr, int m, int n) {
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(arr[i][j] + "\t");
            }
            System.out.println();
        }
    }
}
