package BounteousNature.PYQSCODE;
import java.util.*;
/**
Question 7 [10]
Design a class Colsum to check if the sum of elements in each corresponding column of two
matrices is equal or not. Assume that the two matrices have the same dimensions.
Example:
Input: MATRIX A MATRIX B
Output: Sum of corresponding columns is equal.
The details of the members of the class are given below:
7 4 2
1 3 1
2 5 6
2 3 1
7 5 6
1 4 2
Class name : Colsum
Data members/instance variables:
mat[ ] [ ] : to store the integer array elements
m : to store the number of rows
n : to store the number of columns
Member functions/methods:
Colsum(int mm, int nn) : parameterised constructor to initialise the
data members m = mm and n = nn
void readArray( ) : to accept the elements into the array
boolean check(Colsum A, Colsum B) : to check if the sum of elements in each
column of the objects A and B is equal and
return true otherwise, return false
void print( ) : to display the array elements
Specify the class Colsum giving details of the constructor(int, int), void readArray( ),
boolean check(Colsum, Colsum), and void print( ). Define the main() function to create
objects and call the functions accordingly to enable the task.  */
public class Colsum
{
    int mat[][];
    int m, n;
    Colsum(int mm, int nn){
        m = mm; n = nn;
        mat = new int[m][n];
        for(int i = 0; i < m; i++)
            for(int j = 0; j < n; j++)
                mat[i][j] = 0;
    } 
    void readArray(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the array elements: ");
        for(int i = 0;  i < m; i++){
            System.out.println("Enter the array elements of row " + i + ": ");
            for(int j = 0; j < n; j++)
                mat[i][j] = sc.nextInt();
        }
    }
    boolean check(Colsum A, Colsum B){
        int s1 = 0, s2 = 0;
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                s1 += A.mat[j][i];
                s2 += B.mat[j][i];
            }
            if(s1 != s2)
                    return false;
            s1 = s2 = 0;
        }
        return true;
    }
    void print(){
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                System.out.print(mat[i][j] + " ");
            }
            System.out.println();
        }
    }
    
}