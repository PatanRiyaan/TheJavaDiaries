package Recursion;
import java.util.*;
class Dequeue {
    int front, rear, arr[], limit;
    Dequeue(int l) {
        limit = l;
        arr = new int[limit];
        front = rear = -1;
    }
    void addrear(int val) {
        if (rear == limit - 1)
            System.out.println("Overflow");
        else {
            if (front == -1)
                front = 0;
            rear++;
            arr[rear] = val;
        }
    }
    void addfront(int val) {
        if (front == 0)
            System.out.println("Overflow");
        else {
            if (front == -1) {
                front = rear = 0;
                arr[front] = val;
            } else {
                front--;
                arr[front] = val;
            }
        }
    }
    int delrear() {
        if (front == -1)
            System.out.println("Underflow");
        else {
            int v = arr[rear];
            if (front == rear)
                front = rear = -1;
            else
                rear--;
            return v;
        }
        return -999;
    }
    int delfront() {
        if (front == -1)
            System.out.println("Underflow");
        else {
            int v = arr[front];
            if (front == rear)
                front = rear = -1;
            else
                front++;
            return v;
        }
        return -999;
    }
    void display() {
        if (front == -1)
            System.out.println("Dequeue is empty");
        else {
            System.out.println("The Dequeue is:");
            for (int i = front; i <= rear; i++)
                System.out.print(arr[i] + " || ");
            System.out.println();
        }
    }
    public static void main(String args[]) {
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter the size of the Dequeue:");
        Dequeue ob = new Dequeue(obj.nextInt());
        while (true) {
            System.out.println("\nChoose operation:");
            System.out.println("1. Add from rear");
            System.out.println("2. Add from front");
            System.out.println("3. Delete from front");
            System.out.println("4. Delete from rear");
            System.out.println("5. Display");
            System.out.println("6. Exit");
            switch (obj.nextInt()) {
                case 1:
                    System.out.print("Enter the number: ");
                    ob.addrear(obj.nextInt());
                    break;
                case 2:
                    System.out.print("Enter the number: ");
                    ob.addfront(obj.nextInt());
                    break;
                case 3:
                    System.out.println("Deleted: " + ob.delfront());
                    break;
                case 4:
                    System.out.println("Deleted: " + ob.delrear());
                    break;
                case 5:
                    ob.display();
                    break;
                case 6:
                    System.out.println("Exiting...");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}
