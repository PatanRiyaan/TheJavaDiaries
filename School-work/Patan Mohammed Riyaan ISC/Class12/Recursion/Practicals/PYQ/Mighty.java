package Recursion.Practicals.PYQ;
import java.util.*;
/**
A class Mighty has been defined to create m1 and m2 as mighty numbers from integers n1 and n2.
m1 will become mighty by placing the eventual sum of digits of n2 at the end of n1.
m2 will become mighty by placing the eventual sum of digits of n1 at the end of n2.
Example:
If
n1 = 235, the eventual sum of digits of n1 = 1
n2 = 1061, the eventual sum of digits of n2 = 8
Then
m1 = 2358
m2 = 10611

The class name is: Mighty
Data members/instance variables:
•n1: to store first integer
•n2: to store second integer
•m1: to store the first mighty number
•m2: to store the second mighty number
Methods/Member functions:
•void accept( )	: to initialize data members with legal initial values
•int sumofdigits(int): to return the eventual sum of digits x using recursive technique
•void calMighty( ): to calculate mighty numbers m1 and m2 from inputs
•void display( ): to display m1 and m2

Specify the class Mighty giving details of the constructor ( ), void accept( ), int sumofdigits(int), void calMighty( ) and void display( ).
Define the main( ) function to create an object and call the functions accordingly to enable the task.

 */
public class Mighty
{
    static Scanner sc = new Scanner(System.in);
    int n1, n2, m1, m2;
    Mighty(){n1 = n2 = m1 = m2 = 0;}
    void accept(){
        System.out.println("Enter the first integer: ");
        n1 = sc.nextInt();
        System.out.println("Enter the second integer: ");
        n2 = sc.nextInt();
    }
    int sumofdigits(int x){
        return (x == 0) ? 0 : (x%10 + sumofdigits(x/10));
    }
    void calMighty(){
        int t = sumofdigits(n2); int y = sumofdigits(n1);
        t = sumofdigits(t); y = sumofdigits(y);//incase there are double digits left.
        m1 = n1*10 + t;
        m2 = n2*10 + y;
    }
    void display(){
        System.out.println("The first mighty number is: " + m1);
        System.out.println("The second mighty number is: " + m2);
    }
    public static void main(){
        Mighty ob = new Mighty();
        ob.accept();
        ob.calMighty();
        ob.display();
    }
}