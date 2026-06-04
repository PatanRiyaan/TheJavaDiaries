package BounteousNature;
import java.util.*;
/**
Write a program to declare a single-dimensional array A[] of size L, where L is an integer greater than or equal to 3 
and less than or equal to 50. Allow the user to input integers into this array. Display an appropriate error message for an invalid input.
Perform the following tasks on the array:
a) Display the array.
b) Find and print all equilibrium indices in increasing order. 
An index i (0-based) is called an equilibrium index if the sum of elements on its left equals the sum of elements on its right.
c) If no equilibrium index exists, display an appropriate message.

Test your program with the following data and some random data:

Example 1
INPUT:
L = 7
Array Elements: 2, 3, -1, 8, 4, -2, 2
OUTPUT:
Array: 2, 3, -1, 8, 4, -2, 2
Equilibrium Indices: 3

Example 2
INPUT:
L = 5
Array Elements: 0, -7, 3, -2, 6
OUTPUT:
Array: 0, -7, 3, -2, 6
Equilibrium Indices: 0

Example 3
INPUT:
L = 6
Array Elements: 1, 2, 3, 4, 5, 6
OUTPUT:
Array: 1, 2, 3, 4, 5, 6
Equilibrium Indices: NIL

Example 4
INPUT:
L = 7
Array Elements: -7, 1, 5, 2, -4, 3, 0
OUTPUT:
Array: -7, 1, 5, 2, -4, 3, 0
Equilibrium Indices: 3, 6

Example 5
INPUT:
L = 2
OUTPUT:
INVALID INPUT
 */
public class Equindicies
{
    static Scanner sc = new Scanner(System.in);
    static int L;
    static int ei[] = new int[50];
    Equindicies(int l){
        L = 0;
        if(l < 3 || l > 50){
            System.out.println("INVALID INPUT!");
            System.exit(0);
        }
        else{
            L = l;
            for(int i = 0; i < L; i++)
                ei[i] = 0;
        }
    }

    public void insEle(){
        for(int i = 0; i < L; i++){
            ei[i] = sc.nextInt();
        }
    }

    public void prtA(){
        for(int i = 0; i < L; i++){
            System.out.print(ei[i] + ((i != L - 1) ? ", " : " "));
        }
        System.out.println();
    }

    public int totSum(){
        int s = 0;
        for(int i = 0; i < L; i++)
            s += ei[i];
        return s;
    }
    public static void main(){
        System.out.println("Please enter the length of the array: ");
        int l = sc.nextInt();
        Equindicies ob = new Equindicies(l);
        System.out.println("Enter the elements in the array");
        ob.insEle();
        System.out.println("Array elements: ");
        ob.prtA();
        //to find the equilibrium indicies;
        int tS = ob.totSum();
        int lS = 0;
        boolean found = false;
        System.out.println("Equilibrium indicies: ");
        for(int i = 0; i < l; i++){
            int rS = tS - lS - ei[i];
            if(lS == rS){
                if(found)
                    System.out.print(", ");
                System.out.print(i);
                found = true;
            }
            lS += ei[i];
        }
        if(!found)
                System.out.print("NIL");
        System.out.println();
    }
}
/*
Step 01: Start of the algorithm.
Step 02: Declare an integer variable L.
Step 03: Input the value of L.
Step 04: begin IF L < 3 OR L > 50    Display “INVALID INPUT”.    Stop the algorithm. end IF
Step 05: Declare an integer array A of size L.
Step 06: begin FOR i = 0 till L - 1    Input element into A[i]. end FOR
Step 07: Display all elements of the array A.
Step 08: Initialize totalSum = 0.
Step 09: begin FOR i = 0 till L - 1    totalSum = totalSum + A[i]. end FOR
Step 10: Initialize leftSum = 0 and flag = 0.
Step 11: Display the message “Equilibrium Indices:”.
Step 12: begin FOR i = 0 till L - 1    
rightSum = totalSum - leftSum - A[i].    
begin IF leftSum = rightSum        
Display index i. Set flag ? 1.    
end IF    
leftSum = leftSum + A[i]. 
end FOR
Step 13: begin IF flag = 0    Display “NIL”. end IF
Step 14: End of the algorithm.
 */