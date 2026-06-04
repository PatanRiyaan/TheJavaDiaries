package Recursion.Practicals.PYQ;
import java.util.*;
/**
A class JoinArray has been defined to join two arrays of integer elements. 
The new array should contain:
Elements of the second array from a specified index to the end
Followed by elements of the first array from the start to a specified index
Example:Array1: [9, 7, 4]Array2: [6, 3, 8, 4, 6, 7, 9]Resultant Array: [8, 4, 6, 7, 9, 9, 7, 4]
Class name: JoinArray
Data members/instance variables:
arr[]: integer array
size: integer to store the size of the array
Member functions/methods:
JoinArray(int s): parameterized constructor to initialize size = s
void accept(): to input the elements of the array
JoinArray attach(JoinArray P, JoinArray Q): to return the resultant array after combining arrays P and Q
void display(): to display the array elements
Task:Specify the class JoinArray giving details of the constructor, accept(), attach(), and display().
Define the main() function to create objects and call the functions accordingly. */
public class JoinArray
{
    static Scanner sc = new Scanner(System.in);
    int arr[], size;
    JoinArray(int s){this.size = s; arr = new int[size];}

    void accept(){
        System.out.println("Enter the elements in the array: ");
        for(int i = 0; i < size; i++)
        {
            this.arr[i] = sc.nextInt();
        }
    }

    JoinArray attach(JoinArray P, JoinArray Q){
        JoinArray add = new JoinArray(P.size+Q.size);
        int i = 0;
        System.out.println("Specify the start index of the second array elements: ");
        int si = sc.nextInt();
        for(i = 0; i < Q.size; i++){
            if(si < Q.size)
                add.arr[i] = Q.arr[si++];
            else break;
        }
        System.out.println("Specify the end index of th first array elements ( less than the size of the array ): ");
        int ei = sc.nextInt();
        for(int j = 0; j <= ei; j++){
            add.arr[j + i] = P.arr[j];
        }
        return add;
    }

    void display(){
        System.out.println("The Joined Array is: ");
        for(int i = 0; i < size; i++)
        {
            if(arr[i] == 0) break;
            System.out.print(arr[i] + "  ");
        }
        System.out.println();
    }

    public static void main()
    {
        System.out.println("Please enter the size of the first array:");
        JoinArray P = new JoinArray(sc.nextInt());
        P.accept();
        System.out.println("Please enter the size of the second array:");
        JoinArray Q = new JoinArray(sc.nextInt());
        Q.accept();
        JoinArray X = new JoinArray(P.size + Q.size).attach(P, Q);
        X.display();
    }
}