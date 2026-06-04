package Recursion.Inheritance;
import java.util.*;
/**
A super class Circle has been defined to calculate the area of a circle. Define a subclass Volume
to calculate the volume of a cylinder.
The details of the members of both the classes are given below:
Class name : Circle
Data members/instance variables:
radius : to store the radius in decimals
area : to store the area of a circle
Methods / Member functions:
Circle( ... ) : parameterized constructor to assign values to the
data members
void cal_area() : calculates the area of a circle (?r2
)
void display( ) : to display the area of the circle
Class name Volume
Data members/instance variables:
height : to store the height of the cylinder in decimals
volume : to store the volume of the cylinder in decimals
Methods / Member functions:
Volume( ... ) : parameterized constructor to assign values to the
data members of both the classes
double calculate( ) : to calculate and return the volume of the cylinder
using the formula (?r2
h) where, r is the radius and
h is the height
void display( ) : to display the area of a circle and volume of a
cylinder
Assume that the super class Circle has been defined. Using the concept of inheritance,
specify the class Volume giving the details of the constructor(...), double calculate( ) and
void display( ).
The super class, main function and algorithm need NOT be written.
 */
class Volume extends Circle{
    double height, volume;
    Volume(double radius, double height){
        super(radius);
        this.height = height;
        volume = 0;
    }

    double calculate(){
        return Math.PI * radius * radius * height;
    }

    void display(){
        super.display();
        volume = calculate();
        System.out.println("Area of the cylinder is: " + volume);
    }
}
class Circle{
    double radius, area;
    Circle(double radius){
        this.radius = radius; area = 0;
    }

    void cal_area(){ area = Math.PI * radius * radius;}

    void display(){System.out.println("The area of the circle is: " + area);}
}
public class InheritSP24
{
    public static void main(){
        Volume ob = new Volume(12.5, 13);
        ob.cal_area();
        ob.display();
    }   
}