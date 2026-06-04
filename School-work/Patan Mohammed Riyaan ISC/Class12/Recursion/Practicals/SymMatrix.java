package Recursion.Practicals;
import java.util.*;
/**
Write a program to declare a square matrix A[][] of order M × M where 
‘M’ is the number of rows and the number of columns, such that M must be greater than 2 and less than 10.

Accept the value of M as user input. Display an appropriate message for an invalid input. 
Allow the user to input integers into this matrix. Perform the following tasks:
(a) Display the original matrix.
(b) Check if the given matrix is said to be symmetric or not. 
A square matrix is said to be symmetric, 
if the element of the ith row and jth column is equal to the element of the jth row and ith column.
(c) Find the sum of the elements of left diagonal and the 
sum of the elements of right diagonal of the matrix and display them.
Example 1
INPUT:
M = 3
Enter elements of the matrix:
1 2 3
2 4 5
3 5 6
OUTPUT:
ORIGINAL MATRIX
1 2 3
2 4 5
3 5 6
THE GIVEN MATRIX IS SYMMETRIC.
THE SUM OF THE LEFT DIAGONAL = 11
THE SUM OF THE RIGHT DIAGONAL = 10
Example 2
INPUT:
M = 4
Enter elements of the matrix:
7 8 9 2
4 5 6 3
8 5 3 1
7 6 4 2
OUTPUT:
ORIGINAL MATRIX
7 8 9 2
4 5 6 3
8 5 3 1
7 6 4 2
THE GIVEN MATRIX IS NOT SYMMETRIC.
THE SUM OF THE LEFT DIAGONAL = 17
THE SUM OF THE RIGHT DIAGONAL = 20
Example 3
INPUT: M = 12
OUTPUT: SIZE IS OUT OF RANGE.

 */
public class SymMatrix
{
    //beginning of the program
    static Scanner sc = new Scanner(System.in);
    int A[][], M, sumr, suml; boolean isSym; 
    SymMatrix(int M){
        if(M > 2 && M < 10){
            this.M = M;
            A = new int[M][M];
            sumr = 0; suml = 0; isSym = true;
        } else {System.out.println("INVALID INPUT"); System.exit(0);}
    }

    void accept(){
        for(int i = 0; i < M; i++){
            System.out.println("Row: " + (i+1) + " Elements: " );
            for(int j = 0; j < M; j++)
                A[i][j] = sc.nextInt();
        }
    }

    void printArr()
    {
        for(int i = 0; i < M; i++){
            for(int j = 0; j < M; j++)
            System.out.print(A[i][j] + "\t\t");
            System.out.println();
        }
    }
    
    boolean checkSym()
    {
        for(int i = 0; i < M; i++)
            for(int j = 0; j < M; j++)
            {
                if(A[i][j] != A[j][i])
                    return false;
            }
        return true;
    }
    
    void sumDia()
    {
        for(int i = 0; i < M; i++)
            for(int j = 0; j < M; j++)
            {
                if(i == j)
                suml += A[i][j];
                if(i + j == M-1)
                sumr += A[i][j];
            }
        System.out.println("THE SUM OF THE LEFT DIAGONAL = " + suml);
        System.out.println("THE SUM OF THE RIGHT DIAGONAL = " + sumr);
    }

    public static void main()
    {
        System.out.println("Please enter the order of the square matrix: ");
        SymMatrix call = new SymMatrix(sc.nextInt());
        System.out.println("Please enter the array elements: ");
        call.accept();
        System.out.println("OUTPUT: \nORIGINAL MATRIX:");
        call.printArr();
        if(call.checkSym())
            System.out.println("The Given Matrix is a Symmetric Matrix!");
        else System.out.println("The Given Matrix is a Non Symmetric Matrix!");
        //now we go for sum of diagonals
        call.sumDia();
    }
}