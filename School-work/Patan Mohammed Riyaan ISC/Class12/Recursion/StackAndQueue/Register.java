package Recursion.StackAndQueue;
import java.util.*;

public class Register {
    String stud[];
    int cap, top;

    Register(int max) {
        cap = max;
        top = -1;
        stud = new String[cap];
        for (int i = 0; i < cap; i++) {
            stud[i] = "";
        }
    }

    void push(String n) {
        if (top == cap - 1)
            System.out.println("OVERFLOW");
        else
            stud[++top] = n;
    }

    String pop() {
        if (top < 0)
            return "UNDERFLOW";
        else
            return stud[top--];
    }

    void display() {
        System.out.println("All the names in the register in LIFO order: ");
        for (int i = top; i >= 0; i--) {
            System.out.print(stud[i] + ", ");
        }
        System.out.println();
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the capacity of the register: [<=100] ");
        int max = sc.nextInt();
        Register ob = new Register(max);
        boolean t = true;
        while (t) {
            System.out.println("1 - to insert the name of the student");
            System.out.println("2 - to retrieve the name of the student last entered");
            System.out.println("0 - to exit the loop");
            int c = sc.nextInt();
            sc.nextLine();
            switch (c) {
                case 1:
                    System.out.println("Enter the name of the student: ");
                    String n = sc.nextLine();
                    ob.push(n);
                    ob.display();
                    break;
                case 2:
                    String poppedName = ob.pop();
                    if (!poppedName.equals("UNDERFLOW")) {
                        System.out.println("Name of the last student: " + poppedName);
                        ob.display();
                    } else {
                        System.out.println("UNDERFLOW");
                    }
                    break;
                default:
                    t = false;
            }
        }
    }
}
