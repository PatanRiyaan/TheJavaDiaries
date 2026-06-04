package BounteousNature;
import java.util.*;
/**
Write a program to declare a single-dimensional array of size N, where N is an integer greater than 2 and less than 10. 
Allow the user to input positive integers into this array. Display an appropriate error message for an invalid input.

Rearrange the array in zig-zag order in the form arr0 ? arr1 ? arr2 ? arr3 ? arr4 … using in-place swaps only.

Example:
INPUT: [4, 3, 7, 8, 6, 2, 1]
OUTPUT: [3, 7, 4, 8, 2, 6, 1] after rearranging in zig-zag order.

Perform the following tasks on the array:
a) Display original array.
b) Transform to zig-zag order.
c) Display transformed array.

Test your program with the following data and some random data:

Example 1
INPUT:
N = 5
Array Elements: 20, 5, 25, 30, 18
OUTPUT:
Original Array: 20, 5, 25, 30, 18
Zig-Zag Array: 5, 25, 20, 30, 18

Example 2
INPUT:
N = 8
Array Elements: 100, 50, 175, 25, 12, 150, 17, 200
OUTPUT:
Original Array: 100, 50, 175, 25, 12, 150, 17, 200
Zig-Zag Array: 50, 175, 100, 150, 12, 25, 17, 200

Example 3
INPUT:
N = 6
Array Elements: 21, 4, 34, -2, 9, 10
OUTPUT: INVALID INPUT

Example 4
INPUT:
N = 2
OUTPUT: INVALID INPUT

SADDLE POINT
 */
public class ZigZaggy
{
    public static void main(){
        Scanner sc = new Scanner(System.in);
        //getting the number of elements...
        System.out.println("Please enter the length of SDA: ");
        int N = sc.nextInt();
        //validating the numeber of elements...
        if(N <= 2 || N >= 10){
            System.out.println("INVALID INPUT");
            System.exit(0);
        }
        int A[] = new int[10];//intialising the array 
        //getting the elements one by one...
        System.out.println("Enter the elements one by one: ");
        boolean neg = false; // to check for negative numbers... 
        for(int i = 0; i < N; i++){
            A[i] = sc.nextInt();
            if(A[i] <= 0){
                neg = true;//if negative numebr is present
            }
        }
        //printing the original array with negatives, if any
        System.out.println("Original Array: ");
        for(int i = 0; i < N; i++)
            System.out.print(A[i] + " ");
        System.out.println();
        //checking for any possibility of negative numbers or 0 before performing zig zag order...
        if(neg){
            System.out.println("INVALID INPUT");
            System.exit(0);
        }
        
        System.out.println("Zig Zag Order: ");
        int temp = 0; // temporary variable for in-swap
        for(int i = 0; i < N-1; i++){
            //for even places check if a[i] >= a[i+1]
            //and for odd places check if a[i] <= a[i+1]
            if(i % 2 == 0){
                if(A[i] >= A[i+1]){
                    temp = A[i];
                    A[i] = A[i+1];
                    A[i+1] = temp;
                }
            } else {
                if(A[i] <= A[i+1]){
                    temp = A[i];
                    A[i] = A[i+1];
                    A[i+1] = temp;
                }
            }
        }
        //printing...
        for(int i = 0; i < N; i++)
            System.out.print(A[i] + " ");
        System.out.println();
        //end of the program.
    }
}