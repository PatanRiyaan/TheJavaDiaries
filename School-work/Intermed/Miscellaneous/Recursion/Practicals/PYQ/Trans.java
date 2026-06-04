package Recursion.Practicals.PYQ;
import java.util.*;
/**
A class Trans is defined to find the transpose of a square matrix. 
A transpose of a matrix is obtained by interchanging the elements of the rows and columns.
Example: If size of the matrix = 3, then
ORIGINAL
11	5	7
8	13	9
1	6	20
TRANSPOSE
11	8	1
5	13	6
7	9	20
Some of the members of the class are given below:
Class name: Trans
Data members/instance variables:
arr[][]: to store integers in the matrix
m: integer to store the size of the matrix
Methods/Member functions:
Trans(int mm): parameterized constructor to initialize the data member m = mm
void fillarray(): to enter integer elements in the matrix
void transpose(): to create the transpose of the given matrix
void display(): displays the original matrix and the transposed matrix by invoking the method transpose()
Specify the class Trans giving details of the constructor(), void fillarray(), void transpose() and void display(). 
Define a main() function to create an object and call the functions accordingly to enable the task.
 */
public class Trans
{
    int arr[][], m;
    Trans(int mm){m = mm; arr = new int[m][m];}

    void fillarray(){
        Scanner sc = new Scanner(System.in);
        for(int i = 0; i < m; i++){
            System.out.println("Enter the elements in row " + (i+1));
            for(int j = 0; j < m; j++)
                arr[i][j] = sc.nextInt();
        }
    }

    void transpose(){
        int b[][] = new int[m][m];
        for(int i = 0; i < m; i++)
            for(int j = 0; j < m; j++) 
                b[j][i] = arr[i][j];
        arr = b;
    }

    void display(){
        for(int i =0; i < m; i++){
            for(int j = 0; j < m; j++)
                System.out.print(arr[i][j] + "\t\t");
            System.out.println();
        }
    }
    
    public static void main(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the order of the square matrix: ");
        Trans ob = new Trans(sc.nextInt());
        System.out.println("Enter the array elements");
        ob.fillarray();
        System.out.println("Matrix Elements: ");
        ob.display();
        ob.transpose();
        System.out.println("Transpose Matrix Elements: ");
        ob.display();
    }
}