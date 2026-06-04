package BounteousNature;
import java.util.*;
/**
Write a program to declare a matrix A[][] of order (M × N) where ‘M’ is the number of rows and ‘N’ is the number of columns such that 
both M and N must be greater than 2 and less than 10. Allow the user to input positive integers into this matrix. 
Display appropriate error message for an invalid input.

Perform the following tasks on the matrix:
(a) Display the input matrix.
(b) Compute the sum of prime elements for each row and column.
(c) Identify the row index with maximum prime-sum and the column index with maximum prime-sum.
(d) Print both indices and sums. If no primes found in all, print a message.

Example:
INPUT: M = 3 and N = 4 and array is:

4   5   6   7
8  11  10  13
1   2   3   4
then, OUTPUT:
Row with max prime-sum: 1 (sum = 24)
Column with max prime-sum: 3 (sum = 20)

Test your program for the following data and some random data:

Example 1
INPUT:
M = 4
N = 4
Array elements: 11, 3, 4, 7, 13, 9, 5, 17, 2, 3, 19, 23, 12, 6, 13, 4
OUTPUT:
Original array:

11  3   4   7
13  9   5  17
2  3  19  23
12  6  13   4
Row with max prime-sum: 2 (sum = 47)
Column with max prime-sum: 3 (sum = 47)

Example 2
INPUT:
M = 3
N = 3
Array elements: 2, 6, 4, 11, 5, 9, 12, 7, 13
OUTPUT:
Original array:

2  6   4
11  5   9
12  7  13
Row with max prime-sum: 2 (sum = 20)
Column with max prime-sum: 0 and 2 (sum = 13)

Example 3
INPUT:
M = 3
N = 3
Array elements: 12, 11, -5, 9, 1, 7, 13, 2, 3
OUTPUT: INVALID INPUT

Example 4
INPUT:
M = 2
N = 3
OUTPUT: INVALID INPUT
 */

public class PrimeSum
{
    // Prime checking method
    static boolean isPrime(int n)
    {
        if (n <= 1)
            return false;

        for (int i = 2; i <= Math.sqrt(n); i++)
        {
            if (n % i == 0)
                return false;
        }
        return true;
    }

    public static void main()
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the order of the matrix (M N):");
        int M = sc.nextInt();
        int N = sc.nextInt();

        // Validate dimensions
        if (M <= 2 || M >= 10 || N <= 2 || N >= 10)
        {
            System.out.println("INVALID INPUT");
            return;
        }

        int A[][] = new int[M][N];
        int rowSum[] = new int[M];
        int colSum[] = new int[N];

        System.out.println("Enter the array elements:");
        for (int i = 0; i < M; i++)
        {
            for (int j = 0; j < N; j++)
            {
                A[i][j] = sc.nextInt();
                if (A[i][j] <= 0)
                {
                    System.out.println("INVALID INPUT");
                    return;
                }

                // Single-pass prime aggregation
                if (isPrime(A[i][j]))
                {
                    rowSum[i] += A[i][j];
                    colSum[j] += A[i][j];//WHAT A LEGENDARY IDEA!
                }
            }
        }

        // Display original matrix
        System.out.println("Original array:");
        for (int i = 0; i < M; i++)
        {
            for (int j = 0; j < N; j++)
            {
                System.out.print(A[i][j] + "\t");
            }
            System.out.println();
        }

        // Find maximum row prime-sum
        int maxRowSum = 0;
        for (int i = 0; i < M; i++)
        {
            if (rowSum[i] > maxRowSum)
                maxRowSum = rowSum[i];
        }

        // If no primes exist
        if (maxRowSum == 0)
        {
            System.out.println("No prime numbers found");
            return;
        }

        // Print row indices
        System.out.print("Row with max prime-sum: ");
        for (int i = 0; i < M; i++)
        {
            if (rowSum[i] == maxRowSum)
                System.out.print(i + " ");
        }
        System.out.println("(sum = " + maxRowSum + ")");

        // Find maximum column prime-sum
        int maxColSum = 0;
        for (int j = 0; j < N; j++)
        {
            if (colSum[j] > maxColSum)
                maxColSum = colSum[j];
        }

        // Print column indices
        System.out.print("Column with max prime-sum: ");
        for (int j = 0; j < N; j++)
        {
            if (colSum[j] == maxColSum)
                System.out.print(j + " ");
        }
        System.out.println("(sum = " + maxColSum + ")");
    }
}
