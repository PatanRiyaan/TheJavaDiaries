package Recursion.ObjectBase;
import java.util.Scanner;
class MatrixAdd {
    int arr[][];
    int m, n;

    MatrixAdd(int mm, int nn) {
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

    MatrixAdd addMat(MatrixAdd A) {
        MatrixAdd sum = new MatrixAdd(m, n);
        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                sum.arr[i][j] = this.arr[i][j] + A.arr[i][j];
            }
        }
        return sum;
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
        System.out.print("Enter number of rows: ");
        int r = sc.nextInt();
        System.out.print("Enter number of columns: ");
        int c = sc.nextInt();

        MatrixAdd A = new MatrixAdd(r, c);
        System.out.println("Enter Matrix A elements:");
        A.fillArray();

        MatrixAdd B = new MatrixAdd(r, c);
        System.out.println("Enter Matrix B elements:");
        B.fillArray();

        System.out.println("Matrix A:");
        A.display();
        System.out.println("Matrix B:");
        B.display();

        MatrixAdd res = A.addMat(B);
        System.out.println("Matrix A + B:");
        res.display();
    }
}
