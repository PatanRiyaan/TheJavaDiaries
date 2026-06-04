package Strings;

import java.util.*;
/**
A set is a collection in which there is no duplication of elements. S = {1, 6, 9, 24} is a set of 4 distinct integer elements.
An array of integers may be used to represent a set. Assume that the set contains maximum of 50 elements.
Design a class Set with the following details:
Class Name: St
Data Members/Instance variables:
arr[] : an array of integers to store the elements of the set.
n : an integer to store the total number of elements in the set.'
Memeber Functions/methods:
Set(int nm) : Constructor to initialise n = nm and the array arr[]
void readelements() : reads the elements of the sets.
void displayelements() : displays the elements of the sets.  
int getsize() : returns n, the number of elements of the set.
int has(int ele) : returns 1 if ele belongs to the current set object otherwise 0.
Set intersection(Set d) : intersection of set object d and the current set object, i.e, the set containing the elements that are common to both sets
Set union(Set d) : returns the union of set object d and the correct set object, i.e., the object continaing the elements that are present in both the sets.
Specify the class Set giving detials of the constructor and functions void readelements(), void displayelements() int getsize(), int has(int ele), Set intersection(Set d), and Set union(Set d).
Define a main() function to create set objects and call the fnctions accordingly to enable the task. 
 * @author (your name)
 * @version (a version number or a date)
 */
public class Set
{
    int arr[] = new int[50];
    int n;
    Set(){
        n = 0; 
        for(int i = 0; i < 50; i++) arr[i] = 0;
    }

    Set(int nm){
        this();
        n = nm;
        if((nm > 50)){
            System.out.println("Maximum limit is 50 elements");
            System.exit(0);
        }
        for(int i = 0; i < n; i++) arr[i] = 0;
    }

    void readelements(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the elements one by one: ");
        for(int i = 0; i < n; i++) arr[i] = sc.nextInt();
    }

    void displayelements(){
        System.out.println("The Set is: ");
        System.out.print("{");
        for(int i = 0; i < n; i++){
            System.out.print(arr[i] + ((i != n-1) ? "," : "}"));
        }
        System.out.println();
    }

    int getsize(){ n = arr.length; return n;}

    int has(int ele){
        int flag = 0;
        for(int i = 0; i < n; i++)
            if(ele == arr[i])
                flag = 1;
        return flag;
    }
    
    Set intersection(Set d){
        String inter = "{";
        for(int i = 0; i < getsize(); i++){
            if(has(arr[i]) == 1){
                inter = arr[i] + ", ";
            }
        }
        inter = inter.substring(0, inter.length()-2) + "}";
        
        return d;
    }
}
