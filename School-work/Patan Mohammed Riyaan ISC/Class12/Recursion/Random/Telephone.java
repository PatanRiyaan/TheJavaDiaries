package Recursion.Random;
import java.util.*;
class Detail {
    protected String name;
    protected String address;
    protected String telno;   // keep as String to preserve leading zeros and formatting
    protected double rent;
    public Detail(String name, String address, String telno, double rent) {
        this.name = name;
        this.address = address;
        this.telno = telno;
        this.rent = rent;
    }
    public void show() {
        System.out.println("Customer name : " + name);
        System.out.println("Address       : " + address);
        System.out.println("Telephone No. : " + telno);
        System.out.printf("Monthly rent  : %.2f%n", rent);
    }
}

class Bill extends Detail {
    protected int n;      // number of calls
    protected double amt; // total amount to be paid
    public Bill(String name, String address, String telno, double rent, int n) {
        super(name, address, telno, rent);
        this.n = n;
        this.amt = 0.0;
    }
    public void cal() {
        if (n <= 100) {
            amt = rent;
        } else if (n <= 200) {
            amt = rent + 0.60 * (n - 100);
        } else if (n <= 300) {
            amt = rent + (0.60 * 100) + 0.80 * (n - 200);
        } else {
            amt = rent + (0.60 * 100) + (0.80 * 100) + 1.00 * (n - 300);
        }
    }
    public void show() {
        super.show();
        System.out.println("Number of calls: " + n);
        System.out.printf("Amount to pay  : %.2f%n", amt);
    }
}
public class Telephone{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Customer name: ");
        String n = in.nextLine();
        System.out.print("Address: ");
        String a = in.nextLine();
        System.out.print("Telephone number: ");
        String t = in.nextLine();
        System.out.print("Rent: ");
        double r = Double.parseDouble(in.nextLine());
        System.out.print("Number of calls: ");
        int num = Integer.parseInt(in.nextLine());
        Bill obj = new Bill(n, a, t, r, num);
        obj.cal();
        obj.show();
    }
}

