package java_programs.arrays;
import java.util.*;
class magicsquare
{
    public static void main(String args[])
    {

        Scanner s= new Scanner(System.in);
        System.out.println("Enter the value of n");
        int n=s.nextInt();
        int a[][]=new int[n][n];
        System.out.println("Enter the values of the array");
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                a[i][j]=s.nextInt();
            }
        }

        //display the array A
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {
                System.out.print(a[i][j]+" ");
            }
            System.out.println();
        }

        int sum1=0;
        int sum2=0;
        int sum3=0;
        int sum4=0;
        int sum=0;
        int flag=0;
        //left diagonal
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {   if(i==j)
                    sum3=sum3+a[i][j];
            }
        }
        //right diagonal
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n;j++)
            {   
                if((i+j)==(n-1))
                    sum4=sum4+a[i][j];

            }
        }
       

        //row sum

        int r[]=new int[n];
        int c[]=new int[n];
        for(int j=0;j<n;j++)
        {
            sum=sum+a[0][j];
        }

        for(int i=0;i<n;i++)
        {
            sum1=0;
            for(int j=0;j<n;j++)
            {

                sum1=sum1+a[i][j];

            }
            r[i]=sum1;

        }
        for(int i=0;i<n;i++)
        {

            sum2=0;
            for(int j=0;j<n;j++)
            {

                sum2=sum2+a[j][i];

            }
            c[i]=sum2;

        }

        if(sum3==sum&&sum4==sum)
        {
            for(int k=0;k<n;k++)
            {
                if(c[k]!=sum||r[k]!=sum)
                    flag++;
            }
            if(flag==0)
                System.out.println("It is a magic square");
            else
                System.out.println("It is not a magic square");
        }
        else
            System.out.println("It is not a magic square");
    }
}


