package Recursion.Practicals.PYQ;
import java.util.*;
/**
Design a class Colsum to check if the sum of elements in each corresponding column of two matrices is equal or not. 
Assume that the two matrices have the same dimensions.
Example:
INPUT:
2	3	1
7	5	6
1	4	2
MATRIX A
7	4	2
1	3	1
2	5	6
MATRIX B
OUTPUT: Sum of corresponding columns is equal.
The details of the members of the class are given below:

Class name: Colsum
Data members/instance variables:
mat[][]: to store the integer array elements
m: to store the number of rows
n: to store the number of columns
Member functions/methods:
Colsum(int mm, int nn): parameterized constructor to initialize the data members m = mm and n = nn
void readArray(): to accept the elements into the array
boolean check(Colsum A, Colsum B): to check if the sum of elements in each column of the objects A and B 
is equal and return true, otherwise return false
void print(): to display the array elements
Specify the class Colsum giving details of the constructor, void readArray(), boolean check(Colsum, Colsum), 
and void print(). 
Define the main() function to create objects and call the functions accordingly to enable the task.
 */
public class Colsum
{
    int mat[][], n, m;
    Colsum(){n = m = 0;}
    Colsum(int mm, int nn){ this(); this.m = mm; this.n = nn; this.mat = new int[m][n];}
    void readArray(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the elements one by one: ");
        for(int i = 0; i < m; i++){
            System.out.println("Elements in row " + (i+1));
            for(int j = 0; j < n ; j++){
                mat[i][j] = sc.nextInt();
            }
        }
    }
    boolean check(Colsum A, Colsum B){
        for(int i = 0; i < n; i++){int sum1 = 0, sum2 = 0;
            for(int j = 0; j < m; j++){
                sum1 += A.mat[j][i];
                sum2 += B.mat[j][i];
            }
            if(sum1 != sum2) return false;
        }
        return true;
    }
    void print(){
        System.out.println("The Matrix is: ");
        for(int i = 0; i < m; i++){
            for(int j = 0; j < n; j++){
                System.out.print(mat[i][j] + "\t\t");
            }
            System.out.println();
        }            
    }
    public static void main(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows followed by number of columns for matrices");
        int rows = sc.nextInt();
        int cols = sc.nextInt();
        Colsum A = new Colsum(rows, cols);
        A.readArray();
        Colsum B = new Colsum(rows, cols);
        B.readArray();
        System.out.println("Matrix A");
        A.print();
        System.out.println("Matrix B");
        B.print();
        Colsum ob = new Colsum(rows, cols);
        if(ob.check(A, B))
            System.out.println("Sum of corresponding columns is equal.");
        else System.out.println("Sum of corresponding columns is not equal.");
    }
}