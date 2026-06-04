package java_programs.arrays;
import java.util.Scanner;
class SpiralForm 
{
    public static void main(String[] args)
     { Scanner sc = new Scanner(System.in);
        System.out.println("Enter a value for side");
        int z=sc.nextInt();
        int a[][] = new int[z][z];
        int k,i,up,down,left,right;
        System.out.println("Enter " + z*z +" numbers");
        for(i=0;i<z;i++)
        {
            for(k=0;k<z;k++)
            {
                a[i][k]=sc.nextInt();
            }
        }
        System.out.println("----------------------------- ");
        System.out.println("YOUR SQUARE MATRIX");
        for(i=0;i<z;i++)
        {
            for(k=0;k<z;k++)
            {
                System.out.print(a[i][k]+ " ");
            }
            System.out.println("");
        }
         System.out.println("----------------------------- ");
        System.out.println("In sprial form");
        up = 0;
        down = z - 1;
        left = 0;
        right = z - 1;
        while (up <= down && left <= right) 
        {
            for (i = left; i <= right; ++i) 
            {
                System.out.print(a[up][i] + " ");
            }
            up++;// 1
            for (i = up; i <= down; ++i) 
            {
                System.out.print(a[i][right] + " ");
            }
            right--;// 1
            if (up <= down) // 1 <= 2
            {
                for (i = right; i >= left; --i) // i = 1
                {
                    System.out.print(a[down][i] + " ");
                }
                down--;
            }
            if (left <= right) 
            {
                for (i = down; i >= up; --i) 
                {
                    System.out.print(a[i][left] + " ");
                }
                left++;
            }
        }
    }
}
