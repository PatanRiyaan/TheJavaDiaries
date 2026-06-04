package Recursion.Random;
import java.util.Scanner;
class Perimeter {
    protected double a;  // length
    protected double b;  // breadth
    // Parameterized constructor
    public Perimeter(double x, double y) {
        a = x;
        b = y;
    }
    // Calculate and return perimeter
    public double calculate() {
        return 2 * (a + b);
    }
    // Display length, breadth and perimeter
    public void show() {
        System.out.println("Length = " + a);
        System.out.println("Breadth = " + b);
        System.out.println("Perimeter = " + calculate());
    }
}

class Area extends Perimeter {
    double h;     // height
    double area;  // area of parallelogram
    // Parameterized constructor for Area
    public Area(double x, double y, double z) {
        super(x, y);  // initialize length and breadth in superclass
        h = z;
        area = 0.0;
    }
    // Compute area = breadth × height
    public void doArea() {
        area = b * h;
    }
    // Override show() to display everything including area
    public void show() {
        super.show();               // display length, breadth, perimeter
        System.out.println("Height = " + h);
        System.out.println("Area = " + area);
    }
}
public class Parallelogram {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Length: ");
        double l = Double.parseDouble(in.nextLine());
        System.out.print("Breadth: ");
        double b = Double.parseDouble(in.nextLine());
        System.out.print("Height: ");
        double h = Double.parseDouble(in.nextLine());
        Area obj = new Area(l, b, h);
        obj.doArea();
        obj.show();
        in.close();
    }
}