package Recursion.Inheritance;
import java.util.Scanner;

class Library {
    String name, author;
    double p;
    Library(String name, String author, double p) {
        this.name = name;
        this.author = author;
        this.p = p;
    }
    void show() {
        System.out.println("Book Name: " + name);
        System.out.println("Author: " + author);
        System.out.println("Price: Rs. " + p);
    }
}

class Compute extends Library {
    int d;
    double f; 
    Compute(String name, String author, double p, int d) {
        super(name, author, p);
        this.d = d;
        this.f = 0.0;
    }
    void fine() {
        int excessDays = d - 7;
        if (excessDays > 0) {
            if (excessDays <= 5) {
                f = excessDays * 2.00;
            } else if (excessDays <= 10) {
                f = excessDays * 3.00;
            } else {
                f = excessDays * 5.00;
            }
        } else {
            f = 0.0;
        }
    }
    void show() {
        super.show();
        System.out.println("Number of days taken to return the book: " + d);
        System.out.println("Fine: Rs. " + f);
        double totalAmount = (0.02 * p * d) + f;
        System.out.println("Total amount to be paid: Rs. " + totalAmount);
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter book name: ");
        String name = sc.nextLine();
        System.out.print("Enter author name: ");
        String author = sc.nextLine();
        System.out.print("Enter price of the book: ");
        double price = sc.nextDouble();
        System.out.print("Enter number of days taken to return the book: ");
        int days = sc.nextInt();
        Compute obj = new Compute(name, author, price, days);
        obj.fine();
        obj.show();
        sc.close();
    }
}
