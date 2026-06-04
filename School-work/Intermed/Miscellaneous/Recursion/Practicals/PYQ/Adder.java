package Recursion.Practicals.PYQ;
import java.util.*;
/**
 A class Adder has been defined to add any two accepted time.
Example:
Time A = 6 hours 35 minutes
Time B = 7 hours 45 minutes
Their sum = 14 hours 20 minutes (where 60 minutes = 1 hour)
The details of the members of the class are given below:
Class name: Adder
Data member/instance variable:
a[]: integer array to hold two elements (hours and minutes)
Member functions/methods:
Adder(): constructor to assign 0 to the array elements
void readtime(): to enter the elements of the array
void addtime(Adder X, Adder Y): adds the time of the two parameterized objects X and Y and stores the sum in the current calling object
void disptime(): displays the array elements with an appropriate message (i.e. hours = and minutes = )
Specify the class Adder giving details of the constructor(), void readtime(), void addtime(Adder, Adder) 
and void disptime(). 
Define the main() function to create objects and call the functions accordingly to enable the task.
   */
public class Adder
{
    int a[] = new int[2];
    Adder(){this.a[0] = this.a[1] = 0;}
    void readtime(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Hours: ");
        a[0] = sc.nextInt();
        System.out.println("Minutes: ");
        a[1] = sc.nextInt();
    }
    void addtime(Adder X, Adder Y){
        this.a[0] = X.a[0] + Y.a[0];//hours
        this.a[1] = X.a[1] + Y.a[1];//minutes
        while(this.a[1] >= 60){
            this.a[1] = this.a[1]%60;
            this.a[0] += 1;
        }
    }
    void disptime(){
        System.out.println(a[0] + " hours, " + a[1] + " minutes");
    }
    public static void main()
    {
        System.out.println("Enter time one: ");
        Adder X = new Adder();
        X.readtime();
        System.out.println("Enter time two: ");
        Adder Y = new Adder();
        Y.readtime();
        Adder ob = new Adder();
        ob.addtime(X,Y);
        ob.disptime();
    }
}