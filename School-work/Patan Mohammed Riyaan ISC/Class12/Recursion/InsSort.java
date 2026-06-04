package Recursion;
import java.util.Scanner;

class InsSort {
    int arr[];
    int size;

    // Constructor to initialize array size
    public InsSort(int s) {
        size = s;
        arr = new int[size];
    }

    // Accept array elements from user
    public void getArray() {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter array elements:");
        for (int i = 0; i < size; i++) {
            arr[i] = Integer.parseInt(in.nextLine());
        }
    }

    // Insertion sort in descending order
    public void insertionSort() {
        for (int i = 1; i < size; i++) {
            int key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j] < key) { // descending order condition
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    // Find average of odd numbers
    public double find() {
        int sum = 0, count = 0;
        for (int i = 0; i < size; i++) {
            if (arr[i] % 2 != 0) {
                sum += arr[i];
                count++;
            }
        }
        if (count == 0) return 0; // avoid division by zero
        return (double) sum / count;
    }

    // Display sorted array and average of odd numbers
    public void display() {
        System.out.print("Sorted list (descending): ");
        for (int i = 0; i < size; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        System.out.println("Average of odd numbers: " + find());
    }

    // Main function
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Array size: ");
        int s = Integer.parseInt(in.nextLine());

        InsSort obj = new InsSort(s);
        obj.getArray();
        obj.insertionSort();
        obj.display();
    }
}
