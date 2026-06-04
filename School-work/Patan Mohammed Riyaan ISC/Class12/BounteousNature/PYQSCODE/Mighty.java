package BounteousNature.PYQSCODE;
import java.util.*;
/**
The programs must be written in Java.

Question 6 [10]

A class Mighty has been defined to create m1 and m2 as mighty numbers from integers n1 and n2. 
m1 will become mighty by placing the eventual sum of digits of n2 at the end of n1. 
m2 will become mighty by placing the eventual sum of digits of n1 at the end of n2.

Example: If
n1 = 235, the eventual sum of digits of n1 = 1
n2 = 106, the eventual sum of digits of n2 = 7

then,
m1 = 2357
m2 = 1061

The details of the members of the class are given below:

Class name : Mighty

Data members/instance variables:
n1 : to store first integer
n2 : to store second integer
m1 : to store the first mighty number
m2 : to store the second mighty number

Methods/Member functions:

Mighty() :
constructor to initialise data members with legal initial values

void accept() :
to accept values for n1 and n2

int sumofdigits(int x) :
to return the eventual sum of digits of x using recursive technique

void calMighty() :
to calculate mighty numbers m1 and m2 by invoking sumofdigits()

void display() :
to display mighty numbers m1 and m2

Specify the class Mighty giving details of the constructor(), void accept(), 
int sumofdigits(int), void calMighty() and void display(). 

Define the main() function to create an object and call the functions accordingly 
to enable the task.
 */
public class Mighty
{
    int n1,n2,m1,m2;
    Mighty(){
        n1=n2=m1=m2=0;
    }

    void accept(){
        System.out.println("Enter the value of n1: ");
        Scanner sc = new Scanner(System.in);
        n1 = sc.nextInt();
        System.out.println("Enter the value of n2: ");
        n2 = sc.nextInt();
    }

    int sumofdigits(int x){
        return (x == 0) ? 0 : (x%10 + sumofdigits(x/10));
    }

    void calMighty(){
        int x = sumofdigits(n2), y = sumofdigits(n1);
        while(x > 9) x = sumofdigits(x);
        while(y > 9) y = sumofdigits(y);
        m1 = n1*10 + x;
        m2 = n2*10 + y;
    }

    void display(){
        System.out.println("The mighty numbers are: ");
        System.out.println("m1 = " + m1);
        System.out.println("m2 = " + m2);
    }

    public static void main(){
        Mighty ob = new Mighty();
        ob.accept();
        ob.calMighty();
        ob.display();
    }
}