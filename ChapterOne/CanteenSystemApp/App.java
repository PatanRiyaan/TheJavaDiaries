package ChapterOne.CanteenSystemApp;
import java.util.*;
public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentData studentData = new StudentData();
        System.out.println("Welcome to the Canteen System App!");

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
                studentData.loginStudent(id, password);
                break;
            case 2:
                System.out.println("You have selected to register a new student account.");
                System.out.println("Please enter your name, student ID and password to register.");
                String name = sc.nextLine();
                String newId = sc.nextLine();
                String newPassword = sc.nextLine();
                studentData.registerStudent(name, newId, newPassword);
                studentData.loginStudent(newId, newPassword);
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
    }
}
