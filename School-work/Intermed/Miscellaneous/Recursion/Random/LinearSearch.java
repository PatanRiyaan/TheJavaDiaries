package Recursion.Random;
import java.util.*;

class LinearSearch {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();

        int arr[] = new int[n];
        System.out.println("Enter the array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter the element to search: ");
        int se = sc.nextInt();

        boolean found = false;
        int pos = -1;

        for (int i = 0; i < n; i++) {
            if (arr[i] == se) {
                found = true;
                pos = i;
                break;
            }
        }

        if (found)
            System.out.println("Element found at position: " + (pos + 1));
        else
            System.out.println("Element not found in the array.");
    }
}
