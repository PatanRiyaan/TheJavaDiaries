package Recursion.ObjectBase;
import java.util.*;

/**
 * '.' is called the reference operator sc.nextInt => nxtInt is reference of scanner class
M = (y2 - y1)/(x2 - x1)
Class: Slope
Data Memebers:
double x, y: to store the coordinates
double m: to store the slope
Mmeber Methods:
Slope() : default constructor
Accept() : to input the coordiantes
void calculate(Slope A, Slope B): to calculate slope
void display() : To display the slope
 */
public class Slope
{
    double x, y, m;
    Slope(){
        x = y = m = 0.0D;
    }
    void Accept(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the x - coordinate: ");
        x = sc.nextDouble();
        System.out.println("Enter the y - coordinate: ");
        y = sc.nextDouble();
    }
    void calculate(Slope A, Slope B){
        m = (B.y - A.y)/ (B.x - A.x);
    }
    void display(){
        System.out.println("The slope of the coordinates is: " + m);
    }
    public static void main(String args[]){
        Slope ob = new Slope();
        Slope A = new Slope();
        Slope B = new Slope();
        System.out.println("Enter the coordinates x1 and y1");
        A.Accept();
        System.out.println("Enter the coordinates x2 and y2");
        B.Accept();
        ob.calculate(A, B);
        ob.display();
    }
}