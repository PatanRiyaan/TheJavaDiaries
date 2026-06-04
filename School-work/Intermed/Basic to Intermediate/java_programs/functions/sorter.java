package java_programs.functions;

import java.util.*;
/**
 * QUESTION 21
Class sorter contains an array of 100 integers. Some of the member functions/methods of sorter are given below:

Class Name: sorter
Data Memebrs/instance variables:
ar[]: integer array of maximum size 100.
Member functions/methods:
sorter(): constructor.
void readlist(): to input 100 integers in the array.
void displaylist(): to display the list of sorted integers.
int indexofmin(int startindex): returns the index / subscript of the smallest integer between the
startindex and the last index in the array.
void selectionsort(): sorts the array in ascending order using the selection sort algorithm
by invoking function int indexofmin(int).

Specify the class sorter giving the details of the constructor and the functions void readlist( ), void displaylist( ), int
indexofmin(int startindex) and void selectionsort( ). Define a main( ) to create an object and call the methods to print the array in ascending order.

[ISC 2002]
 * @author (Patan Mohammed Riyaan)
 * @version (a version number or a date)
 */
public class sorter
{
    static Scanner sc = new Scanner(System.in);
    int ar[];
    sorter(){
        ar = new int[100];
    }

    void readlist(){
        Random rand = new Random();
        for(int i = 0; i < 100; i++){
            ar[i] = 0;
        }
        System.out.println("Enter 100 elements in the array: ");
        for(int i = 0; i < 100; i++){
            ar[i] = rand.nextInt( 1000 );
        }
    }

    void displaylist(){
        int n = 1;
        for(int i = 0; i < 100; i++){
            System.out.print(ar[i] + "\t");
            if(i == n*9){
                System.out.println();
                n++;
            }
        }
        System.out.println();
    }

    void selectionsort(){
        for(int i = 0; i < 99; i++){
            int min = i;
            for(int j = i+1; j < 100; j++){
                if(ar[min] > ar[j])
                    min = j;
            }
            int t = ar[i];
            ar[i] = ar[min];
            ar[min] = t;
        }
    }

    public int indexofmin(int startindex){
        int index = 0;
        int min = 0;
        for(int i = startindex; i < 100; i++){
            min = Math.min(min, ar[i]);
        }
        for(int i = startindex; i < 100; i++){
            if(min == ar[i]){
                index = i;
                break;
            }
        }
        return index;
    }

    public static void main(){
        sorter ob = new sorter();
        ob.readlist();
        ob.selectionsort();
        ob.displaylist();
    }
}
