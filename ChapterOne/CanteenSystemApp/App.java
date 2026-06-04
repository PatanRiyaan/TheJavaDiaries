package ChapterOne.CanteenSystemApp;

import java.util.*;
//things required:
//payment interface or portal
//database to store student data and order history. registered students data, id and password is storedeven after terminating the application. order history can be used to provide insights and recommendations to students based on their past orders. we can also use it to track popular items and manage inventory effectively.

public class App {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentData studentData = new StudentData();
        System.out.println("Welcome to the Canteen System App!");
        String studentName = null;
        //Login/Registration menu
        System.out.println("Please select one of the following options:");
        System.out.println("1. To login to your student account");
        System.out.println("2. To register a new student account");
        int opt = sc.nextInt(); // This will be replaced with user input in a real application
        sc.nextLine(); // Consume the newline character left by nextInt()
        switch (opt) {
            case 1:
                System.out.println("You have selected to login to your student account.");
                System.out.println("Please enter your student ID to login.");
                String id = sc.nextLine();
                System.out.println("Please enter your password.");

                String password = sc.nextLine();
                studentName = studentData.loginStudent(id, password);
                if (studentName == null) {
                    System.out.println("Login failed. Please check your student ID and password and try again.");
                    return; // Exit the application if login fails
                }
                break;
            case 2:
                System.out.println("You have selected to register a new student account.");
                System.out.println("Please enter your name, student ID and password to register.");
                String name = sc.nextLine();
                String newId = sc.nextLine();
                String newPassword = sc.nextLine();
                studentData.registerStudent(name, newId, newPassword);
                studentName = studentData.loginStudent(newId, newPassword);
                break;
            default:
                System.out.println("Invalid option selected. Please try again.");
                break;
        }

        //Menu Display
        System.out.println("Here is the menu for today:");
        MenuItem menuItem1 = new MenuItem();
        menuItem1.display();

        //Order Placement
        Order order = new Order();
        order.getorder();
        order.displayBill();

        //Discount using Coupon code
        System.out.println("Do you have a coupon code to apply for a discount? (Y/N)");
        if (Character.toUpperCase(sc.next().charAt(0)) == 'Y') {
            System.out.println("Please enter your coupon code:");
            String couponCode = sc.next();
            order.applyCoupon(couponCode);
        }

        //displaying the final bill after applying the discount
        System.out.println("Student Name: " + studentName);
        Bill bill = new Bill();
        bill.generateBill(order);
    }

}
