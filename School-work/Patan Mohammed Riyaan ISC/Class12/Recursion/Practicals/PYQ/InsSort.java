package Recursion.Practicals.PYQ;
import java.util.*;
/**
A class InsSort contains an array of integers which sorts the elements in a particular order.
Some of the members of the class are given below:
Class name: InsSort
Data members/instance variables:
arr[]: stores the array elements
size: stores the number of elements in the array
Methods/Member functions:
InsSort(int s): constructor to initialize size = s
void getArray(): accepts the array elements
void insertionSort(): sorts the elements of the array in descending order using the Insertion Sort technique
double find(): calculates and returns the average of all the odd numbers in the array
void display(): displays the elements of the array in a sorted order along with the average of all the odd numbers 
in the array by invoking the function find() with an appropriate message
Specify the class InsSort giving details of the constructor(), void getArray(), void insertionSort(), double find() and void display(). 
Define a main() function to create an object and call all the functions accordingly to enable the task.
 */
public class InsSort
{
    static Scanner sc = new Scanner(System.in);
    int arr[], size;
    InsSort(int s){size = s; arr = new int[size];}
    void getArray(){
        System.out.println("Please enter the array elements: ");
        for(int i = 0; i < size; i++){
            arr[i] = sc.nextInt();
        }
    }
    void insertionSort(){
        for(int i = 1; i < size; i++){
            int key = arr[i];
            int j = i - 1;
            while(j >= 0 && key > arr[j]){
                arr[j+1] = arr[j];
                j--;
            }
            arr[j+1] = key;
        }
    }
    double find(){
        double sum = 0; int n = 0;
        for(int i = 0; i < size; i++){
            if(arr[i] % 2 != 0){
                n++;
                sum+=arr[i];
            }
        }
        return sum/n;
    }
    void display(){
        System.out.println("The sorted array: ");
        for(int i = 0; i < size; i++)
            System.out.print(arr[i] + "  ");
        System.out.println("\nThe average of all the odd numbers: " + find());
    }
    public static void main()
    {
        System.out.println("Please enter the size of the array: ");
        InsSort ob = new InsSort(sc.nextInt());
        ob.getArray();
        ob.insertionSort();
        ob.display();
    }
}