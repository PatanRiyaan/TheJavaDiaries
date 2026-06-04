package Recursion.StackAndQueue;
import java.util.*;
/**
Insertion Sort Mechanism 
Complexity of the algorithm: n = number of iterations of i-loop
Inference : In one pass the whole array is sorted, Number of swaps is reduced and the comaprison is also reduced.
Can come as a FITB question
 */
public class InsSort
{
    int a[] = new int[10];int n = 10; int temp = 0, pointer=0;
    int sa[] = new int[10]; int ba[] = new int[10];  int noOfComparisions = 0; int y = 0;
    void accept()
    {
        Scanner sc = new Scanner(System.in);
        noOfComparisions = 0;
        a[0] = -99999;
        for(int i  = 1; i < n; i++)
        {
            System.out.println("Enter element :");
            a[i] = sc.nextInt();
            selecsort(a[i]);
            temp = a[i];
            pointer = i-1;
            while(a[pointer] > temp)
            {
                a[pointer + 1] = a[pointer];
                pointer--;
                noOfComparisions++;
                print(a);
            }
            a[pointer + 1] = temp;
            System.out.println("At the end of the first pass: ");
            print(a);
        }
        System.out.println("Number of comaprisions: " + noOfComparisions);
        sot();
    }
    void selecsort(int i)
    {
        sa[0] = ba[0] = -99999;
        for(int j = y; j < n; j++){
            sa[j] = i; ba[j] = sa[j];
        }
        y++;
    }
    
    void sot()
    {
        noOfComparisions = 0;
        for(int k = 0; k < n; k++)
        {
            System.out.println("Pass " + (k+1));
            int x = k;
            for(int j = k + 1; j < n-1; j++)
            {
                if(sa[k] > sa[j])   x = j;
                noOfComparisions++;
            }
            int temp = sa[x];
            sa[x] = sa[k];
            sa[k] = temp;
        }
        print(sa);
        System.out.println("Number of comaprisions: " + noOfComparisions);
        noOfComparisions = 0;
        for(int k = 0; k < n; k++)
        {
            for(int j = 0; j < n-k-1; j++)
            {
                if(ba[j] > ba[k])
                temp = ba[j];
                ba[j] = ba[k];
                ba[k] = temp;
                noOfComparisions++;
            }
        }
        print(ba);
        System.out.println("Number of comaprisions: " + noOfComparisions);
    }

    void print(int ar[])
    {
        for(int i = 0; i < n; i++)
            System.out.print(ar[i] + " ");
        System.out.println();
    }
}
