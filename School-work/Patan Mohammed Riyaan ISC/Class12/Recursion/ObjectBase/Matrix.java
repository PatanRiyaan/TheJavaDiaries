package Recursion.ObjectBase;
import java.util.*;
/**
A class Matrix continas a 2D array of order n * n and the maximum valye of n = 5;
Class nmae: Matrix
Data memebers:
arr[][] : to store the matrix;
m : to store the numebr of rows
n : to store the number of columns
Member Function
Matrix(int mm, int nn) : paramterised constructor for m =mm; n = nn;
void fillArray() : to get the elements of the matrix
Matrix subMat(Matrix A, Matrix B) : is to subtract Matrix A from matrix B
void display() : print the resultant matrix, A and B.
Matrix Addition Matrix substraction, Matrix multiplication
 */
public class Matrix
{
    static Scanner sc = new Scanner(System.in);
    int arr[][], m, n;
    Matrix(int mm, int nn)
    {
        m = mm; n =nn;
        arr = new int[m][n];
    }

    void fillArray()
    {
        System.out.println("Enter the array elements one by one: ");
        for(int i = 0; i < m; i++)
        {
            System.out.println("Elements in row number: " + (i + 1));
            for(int j = 0; j < n; j++)
                arr[i][j] = sc.nextInt();
        }
    }

    Matrix subMat(Matrix A, Matrix B)
    {
        Matrix smat = new Matrix(m,n);
        for(int i = 0; i < m; i++)
            for(int j = 0; j < n; j++)
                smat.arr[i][j] = A.arr[i][j] - B.arr[i][j];
        return smat;// we return mat because resultant matrix must be returned
    }

    void display()
    {
        System.out.println("The array elements are: ");
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++)
                System.out.print(arr[i][j] + "\t");
            System.out.println();
        }
    }
    
    public static void main()
    {
        System.out.println("Please enter the size of the array A: ");
        System.out.println("Please enter the row size of the array A: ");
        int mm = sc.nextInt();
        System.out.println("Please enter the column size of the array A: ");
        int nn = sc.nextInt();
        Matrix A = new Matrix(mm, nn);
        System.out.println("Elements in A: ");
        A.fillArray();
        System.out.println("Entered Matrix A: ");
        A.display();
        Matrix B = new Matrix(mm, nn);
        System.out.println("Elements in B: ");
        B.fillArray();
        System.out.println("Entered Matrix B: ");
        B.display();
        System.out.println("The resultant matrix is: ");
        Matrix res = new Matrix(mm, nn).subMat(A, B);
        res.display();
    }
}
