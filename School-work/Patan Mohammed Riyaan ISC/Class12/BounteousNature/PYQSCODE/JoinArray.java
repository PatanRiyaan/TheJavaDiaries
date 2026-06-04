package BounteousNature.PYQSCODE;
import java.util.*;
/**
A class JoinArray contains an array of integer elements. Form a new array which will contain 
elements of the second array from last index to first index followed by elements of the first 
array from last index to first index.

Example:
Array1: 9  7  6  4
Array2: 8  3  2  1

Resultant Array:
1  2  3  8  4  6  7  9

The details of the members of the class are given below:

Class name : JoinArray

Data members/instance variables:
arr[] : integer array
size  : integer to store the size of the array

Member functions/methods:

JoinArray(int s) :
parameterised constructor to initialise size = s

void accept() :
to input the elements of the array

JoinArray attach(JoinArray P, JoinArray Q) :
to return the resultant array after combining arrays of objects P and Q 
as per the description given above

void display() :
to display the array elements

Specify the class JoinArray giving details of the constructor(int), void accept(), 
JoinArray attach(JoinArray, JoinArray) and void display(). 

Define the main() function to create objects and call the functions accordingly 
to enable the task.
 */
public class JoinArray
{
    int arr[];
    int size;
    JoinArray(int s){
        size = s;
        arr = new int[s];
        for(int i = 0; i < size; i++) arr[i] = 0;
    }

    void accept(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the array elements: ");
        for(int i = 0; i <size; i++) arr[i] = sc.nextInt();
    }

    JoinArray attach(JoinArray P, JoinArray Q){
        JoinArray Res = new JoinArray(P.size + Q.size);
        for(int i = 0; i < (P.size + Q.size); i++){
            if(i < Q.size)
                Res.arr[i] = Q.arr[Q.size - 1 - i];
            else
                Res.arr[i] = P.arr[P.size - 1 - i + Q.size];
        }
        return Res;
    }
    
    void display(){
        for(int i = 0; i < size; i++){
            System.out.print(arr[i] + " || ");
        }
        System.out.println();
    }
    
    public static void main(){
        JoinArray A = new JoinArray(4);
        A.accept();
        A.display();
        JoinArray B = new JoinArray(4);
        B.accept();
        B.display();
        JoinArray res = new JoinArray(8).attach(A, B);
        res.display();
    }
}