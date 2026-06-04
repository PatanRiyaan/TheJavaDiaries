package Recursion.Inheritance;
import java.util.*;
/**
An interface Shape is defines with a method area() which returns the area of implementing shape.
Create the classes Circle and Rectangle which implements the interface Shape.
These classes have attributes which reflect their dimensions radius for a circle. height and width for a rectangle which are set by teir constructors.
Interface Name: Shape
Member Functions:
double area() : returns the area of implementing shape
Class Name: Circle
Data Memeber
radius : to store radius of the circle in decimal
Member Functions
Circle(int r) : parameterised constructor to initalise data memebers radius = r
double area() : to calculate area of the circle area of circle is 3.14 * radius * radius
Class Name: Rectangle
Data memebers : 
length : to store length of rectabgke in decimal
breadth : to store the breadth in decimal
Member Functions
Rectangle(int l, int b) : parameterised constructpor to initialsie lenght  = l breadth = b;
double area() to caluclate the area of the rectangle area of a rectangle is length * breadth

 */
interface Shape{
    abstract double area();
}
class Circle implements Shape
{
    double radius;
    Circle(int r) { radius = r;}

    public double area()
    {
        return (3.14 * radius * radius); 
    }
}
class Rectangle implements Shape
{
    double length, breadth;
    Rectangle(int l, int b) { length = l; breadth  = b;}

    public double area()
    {
        return (length * breadth); 
    }
}
public class Inter
{
    public static void main()
    {
        System.out.println("Please enter the radius of the circle : ");
        Scanner sc = new Scanner(System.in);
        int r = sc.nextInt();
        Circle ob = new Circle(r);
        System.out.println("The calcualted the area is : " + ob.area());
        System.out.println("Please enter the Length of the Rectangle : ");
        int l = sc.nextInt();
        System.out.println("Please enter the Breadth of the Rectangle : ");
        int b = sc.nextInt();
        Rectangle os = new Rectangle(l, b);
        System.out.println("The calcualted the area is : " + os.area());
    }
}
