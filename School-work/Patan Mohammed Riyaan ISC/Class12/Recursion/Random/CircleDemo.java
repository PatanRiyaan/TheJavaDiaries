package Recursion.Random;
import java.util.Scanner;
class Plane {
    protected int x1;
    protected int y1;
    // Parameterized constructor for point p1
    public Plane(int nx, int ny) {
        x1 = nx;
        y1 = ny;
    }
    // Display coordinates of first point
    public void show() {
        System.out.println("p1(" + x1 + ", " + y1 + ")");
    }
}
class Circle extends Plane {
    int x2;
    int y2;
    double radius;
    double area;
    // Parameterized constructor to initialize both points
    public Circle(int a1, int b1, int a2, int b2) {
        super(a1, b1);  // Initialize p1 using super constructor
        x2 = a2;
        y2 = b2;
        radius = 0.0;
        area = 0.0;
    }
    // Calculate radius (half the diameter) and area
    public void findRadius() {
        // Distance formula: sqrt( (x2-x1)^2 + (y2-y1)^2 )
        double distance = Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
        radius = distance / 2.0;                  // Radius = diameter / 2
        area = Math.PI * radius * radius;         // Area = ?r²
    }
    // Override show() to display complete circle details
    public void show() {
        super.show();                             // Show p1
        System.out.println("p2(" + x2 + ", " + y2 + ")");
        System.out.printf("Radius: %.2f\n", radius);
        System.out.printf("Area: %.2f\n", area);
    }
}
// Driver class as requested
public class CircleDemo {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter x1 of point p1: ");
        int x1 = Integer.parseInt(in.nextLine());
        System.out.print("Enter y1 of point p1: ");
        int y1 = Integer.parseInt(in.nextLine());
        System.out.print("Enter x2 of point p2: ");
        int x2 = Integer.parseInt(in.nextLine());
        System.out.print("Enter y2 of point p2: ");
        int y2 = Integer.parseInt(in.nextLine());

        Circle obj = new Circle(x1, y1, x2, y2);
        obj.findRadius();
        obj.show();

        in.close();
    }
}