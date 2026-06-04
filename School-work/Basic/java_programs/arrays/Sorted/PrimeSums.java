package arrays.Sorted;

import java.util.Scanner;

class PrimeSums {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("M = ");
        int M = in.nextInt();
        System.out.print("N = ");
        int N = in.nextInt();

        // Validate matrix size
        if (M < 3 || M > 9 || N < 3 || N > 9) {
            System.out.println("INVALID INPUT");
            return;
        }

        int[][] A = new int[M][N];
        System.out.println("Enter the elements of the array:");

        // Input matrix and validate positive entries
        for (int i = 0; i < M; i++) {
            for (int j = 0; j < N; j++) {
                A[i][j] = in.nextInt();
                if (A[i][j] < 0) {
                    System.out.println("INVALID INPUT");
                    return;
                }
            }
        }

        // Display original matrix
        System.out.println("Original array:");
        for (int i = 0; i < M; i++) {
            for (int j = 0; j < N; j++) {
                System.out.print(A[i][j] + "\t");
            }
            System.out.println();
        }

        // --- Row-wise prime sum ---
        int maxRowSum = 0;
        String rowIndices = "";
        for (int i = 0; i < M; i++) {
            int rowSum = 0;
            for (int j = 0; j < N; j++) {
                if (isPrime(A[i][j])) {
                    rowSum += A[i][j];
                }
            }
            if (rowSum > maxRowSum) {
                maxRowSum = rowSum;
                rowIndices = i + "";
            } else if (rowSum == maxRowSum && rowSum != 0) {
                rowIndices += " " + i;
            }
        }

        // --- Column-wise prime sum ---
        int maxColSum = 0;
        String colIndices = "";
        for (int j = 0; j < N; j++) {
            int colSum = 0;
            for (int i = 0; i < M; i++) {
                if (isPrime(A[i][j])) {
                    colSum += A[i][j];
                }
            }
            if (colSum > maxColSum) {
                maxColSum = colSum;
                colIndices = j + "";
            } else if (colSum == maxColSum && colSum != 0) {
                colIndices += " " + j;
            }
        }

        // Display results
        if (maxRowSum == 0 && maxColSum == 0) {
            System.out.println("NO PRIME NUMBERS FOUND IN THE MATRIX");
        } else {
            if (maxRowSum > 0)
                System.out.println("Row with max prime-sum: " + rowIndices + " (sum = " + maxRowSum + ")");
            else
                System.out.println("NO PRIME NUMBERS FOUND IN ANY ROW");

            if (maxColSum > 0)
                System.out.println("Column with max prime-sum: " + colIndices + " (sum = " + maxColSum + ")");
            else
                System.out.println("NO PRIME NUMBERS FOUND IN ANY COLUMN");
        }

        in.close();
    }

    // Function to check if a number is prime
    public static boolean isPrime(int num) {
        if (num < 2)
            return false;
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0)
                return false;
        }
        return true;
    }
}
