package Recursion.StackAndQueue;
import java.util.*;

public class InsSorted {
    int n = 10;
    int a[] = new int[n + 1];
    int temp = 0, pointer = 0;
    int noOfComparisions = 0;

    void accept() {
        Scanner sc = new Scanner(System.in);
        noOfComparisions = 0;
        a[0] = -99999;
        for (int i = 1; i <= n; i++) {
            System.out.println("Enter element :");
            a[i] = sc.nextInt();
            temp = a[i];
            pointer = i - 1;
            while (pointer >= 0 && a[pointer] > temp) {
                a[pointer + 1] = a[pointer];
                pointer--;
                noOfComparisions++;
                print(a);
            }
            a[pointer + 1] = temp;
            System.out.println("At the end of the pass: ");
            print(a);
        }
        System.out.println("Number of comparisions: " + noOfComparisions);
    }

    void print(int ar[]) {
        for (int i = 0; i <= n; i++)
            System.out.print(ar[i] + " ");
        System.out.println();
    }

    public static void main(String[] args) {
        InsSorted obj = new InsSorted();
        obj.accept();
    }
}