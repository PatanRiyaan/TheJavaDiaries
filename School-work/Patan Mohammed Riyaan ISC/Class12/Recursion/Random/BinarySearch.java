package Recursion.Random;
import java.util.*;

class BinarySearch {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of elements: ");
        int n = sc.nextInt();

        int arr[] = new int[n];
        System.out.println("Enter the elements in ascending or descending order:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter the element to search: ");
        int se = sc.nextInt();

        boolean isAscending = arr[0] < arr[n - 1]; // Detect array order
        int low = 0, high = n - 1;
        boolean found = false;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (arr[mid] == se) {
                System.out.println("Element found at position: " + (mid + 1));
                found = true;
                break;
            }

            if (isAscending) { 
                if (se < arr[mid])
                    high = mid - 1;
                else
                    low = mid + 1;
            } else { 
                if (se > arr[mid])
                    high = mid - 1;
                else
                    low = mid + 1;
            }
        }

        if (!found)
            System.out.println("Element not found in the array.");
    }
}
