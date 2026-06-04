import java.util.*;

/**
 * Shelf2 is a kind of data structure which can store elements with the restriction that an element can be added from the rear-end and removed from the front-end only.
 * 
 * Class name: Shelf2
 * Data Members/Instance Variables:
 * ele[] : array to hold decimal numbers
 * lim : maximum limit of the shelf
 * front : to point the index of the front end
 * rear : to point the index of the rear end
 * 
 * Member Methods:
 * Shelf2(int n) : constructor to initialize lim = n, front = -1, and rear = -1
 * void pushVal(double v) : to push decimal numbers in the shelf at the rear end if possible, otherwise display the message "SHELF IS FULL"
 * double popVal() : to remove and return the decimal number from the front end of the shelf if any, else returns -999.99
 * void display() : to display the elements of the shelf.
 */
public class Shelf2 {
    static int lim, front, rear;
    static double[] ele;

    Shelf2(int n) {
        lim = n;
        ele = new double[lim];
        front = -1;
        rear = -1;
    }

    // Push a value to the shelf (queue)
    void pushVal(double v) {
        if ((rear + 1) % lim == front) { // Check if the shelf is full
            System.out.println("SHELF IS FULL");
        } else {
            if (front == -1) { // If the queue is empty, initialize front and rear to 0
                front = 0;
            }
            rear = (rear + 1) % lim; // Circular increment for rear
            ele[rear] = v;
        }
    }

    // Pop a value from the shelf (queue)
    double popVal() {
        if (front == -1) { // Shelf2 is empty
            return -999.99;
        } else {
            double temp = ele[front];
            if (front == rear) { // Only one element is left
                front = rear = -1; // Empty the shelf
            } else {
                front = (front + 1) % lim; // Circular increment for front
            }
            return temp;
        }
    }

    // Display the elements of the shelf
    void display() {
        if (front == -1) { // Shelf2 is empty
            System.out.println("SHELF IS EMPTY");
        } else {
            int i = front;
            while (i != rear) { // Loop to print the elements
                System.out.print(ele[i] + " ");
                i = (i + 1) % lim;
            }
            System.out.print(ele[rear]); // Print the last element
            System.out.println();
        }
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the limit of the Shelf2");
        int n = sc.nextInt();
        Shelf2 I = new Shelf2(n);
        boolean x = true;
        
        while (x) {
            System.out.println("Enter the following to perform the functions as and when necessary: ");
            System.out.println("1 : Insert an Element");
            System.out.println("2 : Remove an Element");
            System.out.println("3 : Exit the loop");

            System.out.println("Enter your choice: ");
            n = sc.nextInt();
            switch (n) {
                case 1:
                    System.out.println("Enter the number to be inserted: ");
                    double v = sc.nextDouble();
                    I.pushVal(v);
                    break;
                case 2:
                    double removed = I.popVal();
                    if (removed != -999.99)
                        System.out.println("The element removed is: " + removed);
                    else
                        System.out.println("Shelf2 is Empty");
                    break;
                case 3:
                    x = false;
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }
            I.display();
        }
    }
}
