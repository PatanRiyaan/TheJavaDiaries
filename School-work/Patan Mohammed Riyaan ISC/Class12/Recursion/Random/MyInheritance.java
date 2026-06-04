package Recursion.Random;
import java.util.Scanner;
class Stock {
    protected String item;
    protected int qty;
    protected double rate;
    protected double amt;
    // Parameterized constructor
    public Stock(String i, int q, double r) {
        item = i;
        qty = q;
        rate = r;
        amt = qty * rate;  // Net value of stock
    }
    // Display stock details
    public void display() {
        System.out.println("Item name: " + item);
        System.out.println("Quantity: " + qty);
        System.out.println("Unit price: " + rate);
        System.out.println("Stock value: " + amt);
        System.out.println();  // Blank line for better readability
    }
}
class Purchase extends Stock {
    int pqty;      // Purchased quantity
    double prate;  // Purchased unit price
    // Parameterized constructor for Purchase class
    public Purchase(String i, int q, double r, int pq, double pr) {
        super(i, q, r);  // Initialize Stock class members
        pqty = pq;
        prate = pr;
    }
    // Update stock with purchased items
    public void update() {
        qty += pqty;               // Add purchased quantity
        if (prate != rate) {       // If new rate is different
            rate = prate;          // Update the rate
        }
        amt = qty * rate;          // Recalculate total stock value
    }
    // Override display() to show before and after update
    public void display() {
        System.out.println("BEFORE UPDATION:");
        super.display();    // Show original stock
        update();           // Perform update
        System.out.println("AFTER UPDATION:");
        System.out.println("Item name: " + item);
        System.out.println("Quantity: " + qty);
        System.out.println("Unit price: " + rate);
        System.out.println("Stock value: " + amt);
    }
}
public class MyInheritance{
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Item name: ");
        String i = in.nextLine();
        System.out.print("Quantity: ");
        int q = Integer.parseInt(in.nextLine());
        System.out.print("Rate: ");
        double r = Integer.parseInt(in.nextLine());
        System.out.print("New Quantity: ");
        int pq = Integer.parseInt(in.nextLine());
        System.out.print("New Rate: ");
        double pr = Integer.parseInt(in.nextLine());
        Purchase obj = new Purchase(i, q, r, pq, pr);
        obj.display();
    }
}