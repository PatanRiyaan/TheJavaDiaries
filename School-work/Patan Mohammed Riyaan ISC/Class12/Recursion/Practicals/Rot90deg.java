package Recursion.Practicals;
import java.util.*;
/**
 * Matrix A:
1   2   3
4   5   6
7   8   9
Rotate 90 deg ACW or 270 deg CW:
3   6   9
2   5   8
1   4   7
in 90 deg CW or 270 deg ACW:
7   4   1
8   5   2
9   6   3
 */
public class Rot90deg
{
    static Scanner sc = new Scanner(System.in);
    int A[][], N, B[][];
    Rot90deg(int N)
    {
        this.N = N;
        A = new int[N][N];
        B = new int[N][N];
    }

    void accept()
    {
        System.out.println("Enter the arrya elements: ");
        for(int i =0; i < N; i++)
            for(int j = 0; j < N; j++)
                A[i][j] = sc.nextInt();
    }

    void rotate()
    {
        System.out.println("Rotated Clock wise");
        for(int i = 0; i< N; i++)
            for(int j = 0; j < N; j++)
                B[j][N-1-i] = A[i][j];
        print(B);
        System.out.println("Rotated Anti Clock Wise: ");
        for(int i = 0; i< N; i++)
            for(int j = 0; j < N; j++)
                B[N-1-j][i] = A[i][j];
        print(B);
    }
    
    void print(int arr[][])
    {
        for(int i = 0; i < N; i++)
        {
            for(int j = 0; j < N; j++)
            {
                System.out.print(arr[i][j] + " \t\t");
            }
            System.out.println();
        }
    }
    
    public static void main()
    {
        System.out.println("Please enter the order: ");
        Rot90deg call = new Rot90deg(sc.nextInt());
        call.accept();
        call.rotate();
    }
}