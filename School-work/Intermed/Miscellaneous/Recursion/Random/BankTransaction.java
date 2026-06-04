package Recursion.Random;
import java.util.Scanner;
// Super class Bank (already defined as per question)
class Bank {
    protected String name;
    protected int accno;
    protected double p;  // principal amount
    public Bank(String n, int a, double pr) {
        name = n;
        accno = a;
        p = pr;
    }
    public void display() {
        System.out.println("Customer Name     : " + name);
        System.out.println("Account Number    : " + accno);
        System.out.println("Principal Amount  : " + String.format("%.2f", p));
    }
}
// Sub-class Account using inheritance
class Account extends Bank {
    double amt;  // transaction amount
    // Parameterized constructor
    public Account(String n, int a, double pr) {
        super(n, a, pr);
        amt = 0.0;
    }
    // Deposit money
    public void deposit() {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter amount to deposit: ");
        amt = Double.parseDouble(in.nextLine());
        if (amt > 0) {
            p += amt;
            System.out.println("Amount " + amt + " deposited successfully.");
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }
    // Withdraw money with conditions
    public void withdraw() {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter amount to withdraw: ");
        amt = Double.parseDouble(in.nextLine());
        if (amt > p) {
            System.out.println("INSUFFICIENT BALANCE");
        } else {
            p -= amt;
            System.out.println("Amount " + amt + " withdrawn successfully.");
            if (p < 500) {
                double penalty = (500 - p) / 10.0;
                p -= penalty;
                System.out.println("Balance below 500! Penalty imposed: " + String.format("%.2f", penalty));
                System.out.println("New balance after penalty: " + String.format("%.2f", p));
            }
        }
    }
    // Display all customer and current account details
    public void display() {
        super.display();
        System.out.println("Last Transaction Amount : " + String.format("%.2f", amt));
        System.out.println("Current Balance         : " + String.format("%.2f", p));
        System.out.println("----------------------------------------");
   }
}
// Driver class with menu
public class BankTransaction {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter Customer Name      : ");
        String name = in.nextLine();
        System.out.print("Enter Account Number     : ");
        int accno = Integer.parseInt(in.nextLine());
        System.out.print("Enter Initial Principal  : ");
        double principal = Double.parseDouble(in.nextLine());
        Account customer = new Account(name, accno, principal);
        while (true) {
            System.out.println("\n=== BANK TRANSACTION MENU ===");
            System.out.println("1. Deposit Money");
            System.out.println("2. Withdraw Money");
            System.out.println("3. Display Account Details");
            System.out.println("4. Exit");
            System.out.print("Enter your choice (1-4): ");
            int choice = Integer.parseInt(in.nextLine());
            switch (choice) {
                case 1:
                    customer.deposit();
                    break;
                case 2:
                    customer.withdraw();
                    break;
                case 3:
                    customer.display();
                    break;
                case 4:
                    System.out.println("Thank you for banking with us. Goodbye!");
                    in.close();
                    return;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }
    }
}