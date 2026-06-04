package BounteousNature;
import java.util.*;
/**
Write a program to declare a square matrix A[ ][ ] of order N (N<20).
Allow the user to input positive integers into this matrix. Perform the following tasks on the matrix.
Output the original matrix.
Find the SADDLE POINT for the matrix. A saddle point is an element of the matrix such that it is the minimum element for the row and the maximum element for the column to which it belongs. Saddle point for a given matrix is always unique. If the matrix has no saddle point, output the message "NO SADDLE POINT".
If the matrix has a saddle point element then sort the elements of the left diagonal in ascending order using insertion sort technique. All other elements should remain unchanged.
Test your program for the following data and some random data:

Sample data:

Input:
n = 4

Matrix A[ ][ ]
2	5	6	9
8	4	12	3
6	7	3	1
12	24	2	11
Output:

Matrix A[ ][ ]
2	5	6	9
8	4	12	3
6	7	3	1
12	24	2	11
No Saddle Point

Matrix after sorting the Principal diagonal:

2	5	6	9
8	3	12	3
6	7	4	1
12	24	2	11
Input:
n = 3

Matrix A[ ][ ]
4	6	12
2	8	14
1	3	6
Output:

Matrix A[ ][ ]
4	6	12
2	8	14
1	3	6
Saddle Point = 4

Matrix after sorting the Principal diagonal:

4	6	12
2	6	14
1	3	8

 */
import java.util.*;
class SaddlePointDiagonal{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("N = ");
        int n=sc.nextInt();
        if(n > 20){System.out.println("INVALID INPUT"); return;}
        int[][]A=new int[n][n];
        System.out.println("Element in " + n + " x " + n + " : ");
        for(int i=0;i<n;i++)
            for(int j=0;j<n;j++)
                A[i][j]=sc.nextInt();
        System.out.println("Matrix A[ ][ ]");
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++)
                System.out.print(A[i][j]+"\t");
            System.out.println();
        }
        int saddle=-1,row=-1,col=-1;//initialising the above variables
        for(int i=0;i<n;i++){
            int minCol=0;//finding the position of the min element in the row
            for(int j=1;j<n;j++)
                if(A[i][j]<A[i][minCol])
                    minCol=j;
            boolean ok=true;//ok is a flag variable to affirm the presence of a saddle point
            for(int k=0;k<n;k++)
                if(A[k][minCol]>A[i][minCol]){//here A[i][minCol] represents the min row element
                    ok=false;//if there is any other element in the column such that it is greater than the min row element 
                    break;
                }
            if(ok){
                saddle=A[i][minCol];
                row=i;
                col=minCol;
                break;//becasue for every matrix, there must be a unique saddle point.
            }
        }
        if(saddle==-1)
            System.out.println("NO SADDLE POINT");
        else
            System.out.println("Saddle Point = "+saddle);
        //insertion sort technique to traverse through the assumed SDA principal diagonal.
        for(int i=1;i<n;i++){//from i to N-1
            int key=A[i][i];//key will be the next index after the previous one. Case I is A[1][1]
            int j=i-1;//Used to access the previous element. 
            while(j>=0&&A[j][j]>key){//j is checked for >= 0 becuase j-- has no checking capabilities. 
                //Also, the main condition is A[j][j] > key for ascending order
                A[j+1][j+1]=A[j][j];
                j--;
            }
            A[j+1][j+1]=key;
        }

        System.out.println("Matrix after sorting the Principal diagonal:");
        for(int i=0;i<n;i++){
            for(int j=0;j<n;j++)
                System.out.print(A[i][j]+"\t");
            System.out.println();
        }
    }
}
