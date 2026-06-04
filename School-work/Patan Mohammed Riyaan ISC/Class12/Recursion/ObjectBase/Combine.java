    package Recursion.ObjectBase;
import java.util.*;
/**
 * 
A class Combine contains an array of integers which combines two arrays into a single array including hte duplicate elements if any and sorts the combined array
Data memebrs/Instance Variables:
com[] : integer array
size : size of the array
Member Functions / methods:
Combine(int num) parameterised constructor to assign the size = num;
void inputArray() : to accept array elements
void sort() : sorts the elements of the combined array in ascending order using the selection technique;
void mix(Combine a, Comibine b) : combines the parameteried onject arrays and store the result in the current object's array along with duplicate elements if any
void display() : displays the array elements.

 */
public class Combine
{
    int com[], size;
    Combine(int num) 
    {
        size = num;
        com = new int[size];
        for(int i = 0; i < size; i++) com[i] = 0;
    }

    void inputArray(Scanner sc)
    {
        for(int i = 0; i < size; i++)
        {
            com[i] = sc.nextInt();
        }
    }

    void sort()
    {
        for(int i = 0; i < size-1; i++)
        {
            int min = i;
            for(int j = i+1; j < size; j++)
            {
                if(com[min] > com[j]) min = j;
            }
            int t = com[i];
            com[i] = com[min];
            com[min] = t;
        }
    }
    void mix(Combine a, Combine b)
    {
        for(int i = 0; i < a.size; i++)
            com[i] = a.com[i];
        for(int i = 0; i < b.size; i++)
            com[i + a.size] = b.com[i];
        sort();
    }
    void display()
    {
        System.out.println("The Combined Array is: ");
        for(int i = 0; i < size; i++)
        {
            System.out.print(com[i] + ",");
        }
        System.out.println();
    }
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        int t = 0;
        System.out.println("Enter the size of array A :");
        int size = sc.nextInt();
        t += size;
        Combine A = new Combine(size);
        System.out.println("Enter the elements of array A :");
        A.inputArray(sc);
        System.out.println("Enter the size of array B :");
        size = sc.nextInt();
        t+=size;
        Combine B = new Combine(size);
        System.out.println("Enter the elements of array B :");
        B.inputArray(sc);
        Combine ob = new Combine(t);
        ob.mix(A, B);
        ob.display();
    }
}
