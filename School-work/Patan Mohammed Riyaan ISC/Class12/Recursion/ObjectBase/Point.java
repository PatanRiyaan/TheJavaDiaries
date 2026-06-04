package Recursion.ObjectBase;
import java.util.*;
/**
     * [ISC 2010]
    the coordinate of a point on a two dimensional plane can be represented by P(x,y);
    an 'x' co-ordnate and a 'y' co-ordinate
    Co-ordinates of the midpoint between the points (2,3), (4,7) can be calculated as: (2+4)/2, (3+7)/2
    =(3,5)
    Class Name: Point
    Datamemebers: x, y: to store x, y co-oridnates
    Member functions:
    Point(): constructor to initialise x = 0, y = 0;
    void readpoint(): to input the coodinates x and y
    void displaypoint(): to print x, y using suitable headings
    Point midpoint(Point A, Point B): to calculate the midpoint betwen the two given points p1 ans p2 and returns them.
What is the ue/advantage of retrning object from a function and when it is required?
 */
public class Point
{
    double x, y;
    Point(){x = y = 0;}
    void readpoint(){Scanner sc = new Scanner(System.in);
        System.out.println("Enter the x co-ordinate:");
        x = sc.nextDouble();
        System.out.println("Enter the y co-ordinate:");
        y = sc.nextDouble();
    }
    void displaypoint(){
        System.out.println("(" + x + "," + y + ")");
    }
    Point midpoint(Point A, Point B){
        Point res = new Point();
        res.x = (A.x + B.x)/2;
        res.y = (A.y + B.y)/2;
        return res;
    }
    public static void main(){
        Point A = new Point();
        A.readpoint();
        System.out.println("Co-ordinates of point A:");
        A.displaypoint();
        Point B = new Point();
        B.readpoint();
        System.out.println("Co-ordinates of point B:");
        B.displaypoint();
        Point ob = new Point().midpoint(A, B);
        System.out.println("Co-ordinates of midpoint: (" + ob.x + "," + ob.y + ")");
    }
}
