package Recursion.ObjectBase;

import java.util.Scanner;
class MatrixMultiply {
    int arr[][];
    int m, n;

    MatrixMultiply(int mm, int nn) {
        if(mm > 25)
            m = 25;
        else
            m = mm;
        if(nn > 25)
            n = 25;
        else
            n = nn;
        arr = new int[m][n];
    }

    void fillArray() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the elements of the matrix:");
        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
    }

    MatrixMultiply product(MatrixMultiply B) {
        if(this.n != B.m) {
            System.out.println("Matrix multiplication not possible!");
            return new MatrixMultiply(0, 0);
        }
        MatrixMultiply prod = new MatrixMultiply(this.m, B.n);
        for(int i = 0; i < this.m; i++) {
            for(int j = 0; j < B.n; j++) {
                prod.arr[i][j] = 0;
                for(int k = 0; k < this.n; k++) {
                    prod.arr[i][j] += this.arr[i][k] * B.arr[k][j];
                }
            }
        }
        return prod;
    }

    void display() {
        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                System.out.print(arr[i][j] + "\t");
            }
            System.out.println();
        }
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of rows for Matrix A: ");
        int r1 = sc.nextInt();
        System.out.print("Enter number of columns for Matrix A: ");
        int c1 = sc.nextInt();
        MatrixMultiply A = new MatrixMultiply(r1, c1);
        System.out.println("Enter Matrix A elements:");
        A.fillArray();

        System.out.print("Enter number of rows for Matrix B: ");
        int r2 = sc.nextInt();
        System.out.print("Enter number of columns for Matrix B: ");
        int c2 = sc.nextInt();
        MatrixMultiply B = new MatrixMultiply(r2, c2);
        System.out.println("Enter Matrix B elements:");
        B.fillArray();

        if(c1 != r2) {
            System.out.println("Matrix multiplication not possible!");
            return;
        }

        System.out.println("Matrix A:");
        A.display();
        System.out.println("Matrix B:");
        B.display();

        MatrixMultiply res = A.product(B);
        System.out.println("Matrix A × B:");
        res.display();
    }
}
