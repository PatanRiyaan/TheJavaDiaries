package Recursion.Practicals;


/**
Write a program to declare a square matrix M[][] of order (N × N) where ‘N’ must be greater than 3 and less than 10. Allow the user to input positive integers into this matrix. Perform the following tasks on the matrix:

(a) Sort the boundary elements in ascending order using any standard sorting technique and rearrange them in the matrix in clockwise manner.
(b) Calculate the product of the non-boundary elements.
(c) Display the original matrix, rearranged matrix and only the non-boundary elements of the rearranged matrix with their product.
Test your program for the following data and some random data:

Example 1
INPUT: N = 4

11    2    5    7
8    10    9    4
15    5    3    11
1    17    14    8
OUTPUT: ORIGINAL MATRIX

11    2    5    7
8    10    9    4
15    5    3    11
1    17    14    8
REARRANGED MATRIX

1    2    4    5
17    10    9    7
15    5    3    8
14    11    11    8
NON-BOUNDARY ELEMENTS

10    9
5    3
PRODUCT OF THE NON-BOUNDARY ELEMENTS = 1350
Example 2
INPUT: N = 5

7    4    1    9    5
8    2    6    10    19
13    1    3    5    1
10    0    5    12    16
1    8    17    6    8
OUTPUT: ORIGINAL MATRIX

7    4    1    9    5
8    2    6    10    19
13    1    3    5    1
10    0    5    12    16
1    8    17    6    8
REARRANGED MATRIX

1    1    1    4    5
19    2    6    10    6
17    1    3    5    7
16    0    5    12    8
13    10    9    8    8
NON-BOUNDARY ELEMENTS

2    6    10
1    3    5
0    5    12
PRODUCT OF THE NON-BOUNDARY ELEMENTS = 0
Example 3
INPUT: N = 2
OUTPUT: SIZE OUT OF RANGE
 */
import java.util.*;
public class BoundarySortMatrix {
    
    // Function to extract boundary elements into a 1D array
    static int[] extractBoundary(int[][] M, int N) {
        int size = 4 * (N - 1); // number of boundary elements
        int[] boundary = new int[size];
        int k = 0;

        // Top row
        for (int j = 0; j < N; j++) boundary[k++] = M[0][j];
        // Right column
        for (int i = 1; i < N - 1; i++) boundary[k++] = M[i][N - 1];
        // Bottom row
        for (int j = N - 1; j >= 0; j--) boundary[k++] = M[N - 1][j];
        // Left column
        for (int i = N - 2; i > 0; i--) boundary[k++] = M[i][0];

        return boundary;
    }

    // Function to put boundary back in clockwise order
    static void putBoundary(int[][] M, int N, int[] boundary) {
        int k = 0;

        // Top row
        for (int j = 0; j < N; j++) M[0][j] = boundary[k++];
        // Right column
        for (int i = 1; i < N - 1; i++) M[i][N - 1] = boundary[k++];
        // Bottom row
        for (int j = N - 1; j >= 0; j--) M[N - 1][j] = boundary[k++];
        // Left column
        for (int i = N - 2; i > 0; i--) M[i][0] = boundary[k++];
    }

    // Insertion sort (ascending)
    static void insertionSort(int[] arr) {
        for (int i = 1; i < arr.length; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] > key) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    // Function to calculate product of non-boundary elements
    static long productNonBoundary(int[][] M, int N) {
        long product = 1;
        boolean hasElements = false;
        for (int i = 1; i < N - 1; i++) {
            for (int j = 1; j < N - 1; j++) {
                product *= M[i][j];
                hasElements = true;
            }
        }
        return hasElements ? product : 0;
    }

    // Print matrix
    static void printMatrix(int[][] M, int N) {
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                System.out.print(M[i][j] + "\t");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter order N of square matrix: ");
        int N = sc.nextInt();

        if (N <= 3 || N >= 10) {
            System.out.println("SIZE OUT OF RANGE");
            return;
        }

        int[][] M = new int[N][N];

        System.out.println("Enter matrix elements:");
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                M[i][j] = sc.nextInt();
            }
        }

        // Save original copy
        int[][] original = new int[N][N];
        for (int i = 0; i < N; i++) {
            System.arraycopy(M[i], 0, original[i], 0, N);
        }

        System.out.println("ORIGINAL MATRIX");
        printMatrix(original, N);

        // Step 1: Extract boundary
        int[] boundary = extractBoundary(M, N);

        // Step 2: Sort
        insertionSort(boundary);

        // Step 3: Put back
        putBoundary(M, N, boundary);

        System.out.println("REARRANGED MATRIX");
        printMatrix(M, N);

        System.out.println("NON-BOUNDARY ELEMENTS");
        for (int i = 1; i < N - 1; i++) {
            for (int j = 1; j < N - 1; j++) {
                System.out.print(M[i][j] + "\t");
            }
            System.out.println();
        }

        long product = productNonBoundary(M, N);
        System.out.println("PRODUCT OF THE NON-BOUNDARY ELEMENTS = " + product);
    }
}
