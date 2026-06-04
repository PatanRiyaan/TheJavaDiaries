package patan;
import java.util.*;
/**
 * Write a description of class MatRev here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class MatRev
{
    int arr[][] = new int[100][100];
    int m, n;
    static Scanner sc = new Scanner(System.in);
    MatRev(int mm, int nn)
    {
        m = mm; n = nn; 
        for(int i = 0; i < 100; i++)
            for(int j = 0; j < 100; j++)
                arr[i][j] = 0;
    }

    void fillarray()
    {
        System.out.println("Enter the elements in the array: ");
        for(int i = 0; i < m; i++)
            for(int j = 0; j < n; j++){
                arr[i][j] = sc.nextInt();
            }
    }

    int reverse(int x)
    {
        int dum = x, counter = Integer.toString(dum).length()-1;
        x = 0;
        while(dum != 0)
        {
            x += dum%10 * (int)Math.pow(10, counter--);
            dum/=10;
        }
        return x;
    }

    void revMat(MatRev P)
    {
        show();
        for(int i = 0; i < m; i++)
            for(int j = 0; j < n ; j++)
            {
                this.arr[i][j] = reverse(P.arr[i][j]);
            }
    }

    void show()
    {
        for(int i = 0; i < m; i++)
        {
            for(int j = 0; j < n; j++)
            {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
    
    public static void main(String args[])
    {
        System.out.println("Enter the number of rows and columns");
        int mm = sc.nextInt();
        int nn = sc.nextInt();
        MatRev ob = new MatRev(mm, nn);
        ob.fillarray();
        MatRev ob1 = new MatRev(mm, nn);
        ob1.revMat(ob);
        System.out.println("Original Matrix");
        ob.show();
        System.out.println("Reversed Matrix");
        ob1.show();
    }
}
