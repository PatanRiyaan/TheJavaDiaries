package Recursion.ObjectBase;
import java.util.*;
/**
An Automorphic number is a number whose square ends with the given number 
itself. E.g. (5)2 = 25, (25)2 = 625, (76)2 = 5776.
Design a class Automorphic to check if numbers in the given range are 
Automorphic numbers or not. The member functions and data members of the 
class are given below:
Class Name : Automorphic
Data members/instance variables:
l, u :lower and upper limits of the range
count :frequency of the automorphic numbers in the range l and u
Member functions :
Automorphic(int l, int u): parameterised constructor to assign values to data 
members
boolean check(int n) : to check if n is an automorphic number. If yes it returns 
true otherwise returns false.
void list( ) : to check all the numbers between the range l and u, by 
calling check(int n) and to display only the automorphic 
numbers. Also to display the frequency of the 
automorphic numbers in the given range.
Specify the class Automorphic giving details of the parameterised constructor, 
boolean check(int n) and void list( ). Create one object in the main( )method and 
call all the methods appropriately.
Sample input
Enter the lower limit of the range->1
Enter the upper limit of the range->1000
Sample output
List of Automorphic numbers from 1 to 1000 :
Number Square 
1 1
5 25
6 36
25 625
76 5776
376 141376
625 390625
Frequency of Automorphic numbers between 1 to 1000 : 
 */

public class Automorphic{
    int l, u;
    int count;

    Automorphic(int l, int u){ 
        this.l = l; 
        this.u = u;
        //so that the current objects reference can be assigned, do no tmake this mistake ever again!!!
    }

    boolean check(int n){
        // int digits = (int)Math.log10(n) + 1;
        // int ch = n*n % (int)Math.pow(10, digits);        
        // return ch == n;
        int a = 1;
        for(int c = n; c > 0; c/=10)    a*=10;
        return (n*n%a) == n;
    }

    void list(){
        System.out.println("List of Automorhphic numbers from " + l + " to " + u + " :");
        System.out.println("Number \t\t Square");
        for(int i = l; i <= u; i++)
        {
            if(check(i)){
                count = count  + 1;
                System.out.println(i + " \t\t " + (i*i));
            }
        }
        System.out.println("Frequency of Automorphic numbers between " + l + " to " + u + " : " + count);
    }

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the lower limit of the range -> ");
        int l1 = sc.nextInt();
        System.out.print("\nEnter the upper limit of the range -> ");
        int u1 = sc.nextInt();
        System.out.println(l1 + " " + u1);
        Automorphic ob = new Automorphic(l1, u1);
        ob.list();
    }
}