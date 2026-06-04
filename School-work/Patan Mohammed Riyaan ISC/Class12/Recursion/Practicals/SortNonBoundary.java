package Recursion.Practicals;
/**
Question 2
Write a program to declare a square matrix A[][] of order (M × M) where 'M' must be greater than 3 and less than 10. 
Allow the user to input positive integers into this matrix. Perform the following tasks on the matrix:

Sort the non-boundary elements in ascending order using any standard sorting technique and rearrange them in the matrix.
Calculate the sum of both the diagonals.
Display the original matrix, rearranged matrix and only the diagonal elements of the rearranged matrix with their sum.
Test your program for the following data and some random data:

Example 1

INPUT:
M = 4
9    2    1    5
8   13   8    4
15   6   3    11
7   12   23   8

OUTPUT:
ORIGINAL MATRIX
9    2    1    5
8   13   8    4
15   6   3    11
7   12   23   8
REARRANGED MATRIX
9    2    1    5
8    3    6    4
15  8   13  11
7   12   23   8
DIAGONAL ELEMENTS
9            5
    3    6    
    8   13  
7             8
SUM OF THE DIAGONAL ELEMENTS = 59

Example 2

INPUT:
M = 5
7    4    1    9    5
8    2    6   10   19
13  1    3    5    1
10  0    5   12   16
1    8   17   6    8

OUTPUT:
ORIGINAL MATRIX
7    4    1    9    5
8    2    6   10   19
13  1    3    5    1
10  0    5   12   16
1    8   17   6    8
REARRANGED MATRIX
7    4    1    9    5
8    0    1    2    19
13  3    5    5    1
10  6   10  12   16
1    8   17   6    8
DIAGONAL ELEMENTS
7                5
    0        2    
          5        
     6       12   
1                 8
SUM OF THE DIAGONAL ELEMENTS = 46

Example 3

INPUT:
M = 3

OUTPUT:
THE MATRIX SIZE IS OUT OF RANGE.
 */
import java.util.Scanner;

public class SortNonBoundary {

    // Function to input matrix
    public static void inputMatrix(int[][] A, Scanner sc) {
        System.out.println("Enter the elements of the matrix:");
        for (int i = 0; i < A.length; i++) {
            for (int j = 0; j < A[i].length; j++) {
                A[i][j] = sc.nextInt();
            }
        }
    }

    // Function to copy matrix
    public static int[][] copyMatrix(int[][] A) {
        int[][] copy = new int[A.length][A.length];
        for (int i = 0; i < A.length; i++) {
            for (int j = 0; j < A.length; j++) {
                copy[i][j] = A[i][j];
            }
        }
        return copy;
    }

    // Function to extract non-boundary elements
    public static int[] extractNonBoundary(int[][] A) {
        int n = A.length;
        int[] nonBoundary = new int[(n - 2) * (n - 2)];
        int k = 0;
        for (int i = 1; i < n - 1; i++) {
            for (int j = 1; j < n - 1; j++) {
                nonBoundary[k++] = A[i][j];
            }
        }
        return nonBoundary;
    }

    // Function to sort array using insertion sort
    public static void insertionSort(int[] arr) {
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

    // Function to put sorted elements back into matrix
    public static void fillNonBoundary(int[][] A, int[] sorted) {
        int n = A.length;
        int k = 0;
        for (int i = 1; i < n - 1; i++) {
            for (int j = 1; j < n - 1; j++) {
                A[i][j] = sorted[k++];
            }
        }
    }

    // Function to display a matrix
    public static void printMatrix(int[][] A) {
        for (int[] row : A) {
            for (int val : row) {
                System.out.print(val + "\t");
            }
            System.out.println();
        }
    }

    // Function to display diagonals and return their sum
    public static int displayDiagonals(int[][] A) {
        int n = A.length;
        int sum = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                if (i == j || i + j == n - 1) {
                    System.out.print(A[i][j] + "\t");
                    sum += A[i][j];
                } else {
                    System.out.print("\t");
                }
            }
            System.out.println();
        }
        return sum;
    }

    // MAIN method
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input size
        System.out.print("Enter the order of the matrix (M): ");
        int M = sc.nextInt();

        if (M <= 3 || M >= 10) {
            System.out.println("THE MATRIX SIZE IS OUT OF RANGE.");
            return;
        }

        int[][] A = new int[M][M];
        inputMatrix(A, sc);  // Step 1: Input
        int[][] original = copyMatrix(A); // Step 2: Store copy

        int[] nonBoundary = extractNonBoundary(A); // Step 3: Extract
        insertionSort(nonBoundary);                // Step 4: Sort
        fillNonBoundary(A, nonBoundary);           // Step 5: Fill back

        System.out.println("ORIGINAL MATRIX");
        printMatrix(original);

        System.out.println("REARRANGED MATRIX");
        printMatrix(A);

        System.out.println("DIAGONAL ELEMENTS");
        int sum = displayDiagonals(A);

        System.out.println("SUM OF THE DIAGONAL ELEMENTS = " + sum);
    }
}