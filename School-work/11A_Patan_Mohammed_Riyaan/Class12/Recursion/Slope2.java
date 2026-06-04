package Recursion;
import java.util.*;

/**
 * '.' is called the reference operator sc.nextInt => nxtInt is reference of scanner class
M = (y2 - y1)/(x2 - x1)
Class: Slope2
Data Memebers:
double x, y: to store the coordinates
double m: to store the slope
Mmeber Methods:
Slope2() : default constructor
Accept() : to input the coordiantes
void calculate(Slope2 A, Slope2 B): to calculate slope
display() : To display the slope
 */
public class Slope2
{
    double x, y, m;
    Slope2(){
        x = y = m = 0.0D;
    }
    void Accept(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the x - coordinate: ");
        x = sc.nextDouble();
        System.out.println("Enter the y - coordinate: ");
        y = sc.nextDouble();
    }
    Slope2 calculate(Slope2 A, Slope2 B){
        Slope2 res = new Slope2();
        res.m = (B.y - A.y)/ (B.x - A.x);
        return res;
    }
    void display(){
        System.out.println("The slope of the coordinates is: " + m);
    }
    public static void main(String args[]){
        
        Slope2 A = new Slope2();
        Slope2 B = new Slope2();
        System.out.println("Enter the coordinates x1 and y1");
        A.Accept();
        System.out.println("Enter the coordinates x2 and y2");
        B.Accept();
        Slope2 ob = new Slope2().calculate(A, B);
        ob.display();
    }
}
