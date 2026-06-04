package Recursion;
import java.util.*;
/**
 * [ISC-2015]
A class Admission contains admission numbers of 100 students that re already arranged in ascending order.
Some of the data members and memeber functions of the class are given below:
Class Name: Admission
Data Members/Instance Variables:
Adno[] : integer array to store admission numbers.
Memeber functions/methods:
Admission(int nn): constructor to initialise the array elements.
void fillArray(): to accept te elements/admission numbers into the array in ascending order.
int binSearch(int l, int u, int v) : to search a particular admission number (v) using binar search and recursion echnique and return  if found else -1.

 */
public class Admission
{
    int Adno[] = new int[100];
    Admission(int nn){
        Adno = new int[nn];
        for(int i = 0; i < nn; i++)
            Adno[i] = 0;
    }

    void fillArray(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter the numbers in ascending order: ");
        for(int i = 0; i < Adno.length; i++)
            Adno[i] = sc.nextInt();
    }

    int binSearch(int l, int u, int v){
        int m = (l+u)/2;
        if(l < u){
            if(Adno[m] > v)
                return binSearch(l, (m-1), v);
            else if(Adno[m] < v)
                return binSearch((m+1), u, v);
            else if(Adno[m] == v)
                return 1;
        }
        return -1;
    }

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter size of the array: ");
        int nn = sc.nextInt();
        Admission ob = new Admission(nn);
        ob.fillArray();
        System.out.println("Please enter the admission number to be searched in the array: ");
        int v = sc.nextInt();
        if(ob.binSearch(0, nn-1, v) == 1)
            System.out.println("The number was found!");
        else 
            System.out.println("The number was not found!");
    }
}
