package Recursion;

import java.util.*;

public class Sorter {

    int arr[];

    // Constructor
    Sorter() {
        arr = new int[5];
    }

    // Method to input 100 integers
    void readlist() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 5 integers:");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
    }

    // Method to find index of smallest element from startindex
    int indexofmin(int startindex) {
        int min = startindex;
        for (int i = startindex + 1; i < arr.length; i++) {
            if (arr[i] < arr[min])
                min = i;
        }
        return min;
    }

    // Method to perform selection sort
    void selectionsort() {
        for (int i = 0; i < arr.length - 1; i++) {
            int min = indexofmin(i);
            int temp = arr[i];
            arr[i] = arr[min];
            arr[min] = temp;
        }
    }

    // Method to display the sorted list
    void displaylist() {
        System.out.println("The sorted list is:");
        for (int i = 0; i < arr.length; i++)
            System.out.print(arr[i] + " ");
    }
}
