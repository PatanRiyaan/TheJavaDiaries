package Recursion.Practicals;
import java.util.*;
/**
Matrix A:
1   2   3
4   5   6
7   8   9
Rotated by 180 degrees ACW
9   8   7
6   5   4
3   2   1
 */
public class Rot180deg
{
    static Scanner sc = new Scanner(System.in);
    int A[][], N, B[][];
    Rot180deg(int N)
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
                B[N-1-j][N-1-i] = A[i][j];
        print(B);
        System.out.println("Rotated Anti Clock Wise: ");
        for(int i = 0; i< N; i++)
            for(int j = 0; j < N; j++)
                B[N-1-i][N-1-j] = A[i][j];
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
        Rot180deg call = new Rot180deg(sc.nextInt());
        call.accept();
        call.rotate();
    }
}
