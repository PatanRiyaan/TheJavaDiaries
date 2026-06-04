package patan;

import java.util.*;

/**
 * Shelf is a kind of data structure that can store elements with the restriction that an element can be added from the rear-end and removed from the front-end only.
 * 
 * Class name: Shelf
 * Data Members/Instance Variables:
 * ele[] : array to hold decimal numbers
 * lim : maximum limit of the shelf
 * front : to point the index of the front end
 * rear : to point the index of the rear end
 * 
 * Member Methods:
 * Shelf(int n) : constructor to initialize lim = n, front = -1, and rear = -1
 * void pushVal(double v) : to push decimal numbers in the shelf at the rear end if possible, otherwise display the message "SHELF IS FULL"
 * double popVal() : to remove and return the decimal number from the front end of the shelf if any, else returns -999.99
 * void display() : to display the elements of the shelf.
 */
public class Shelf {
    static int lim, front, rear;
    static double[] ele;

    Shelf(int n) {
        lim = n;
        ele = new double[lim];
        front = -1;
        rear = -1;
    }

    void pushVal(double v) {
        if (rear >= lim - 1) { 
            System.out.println("SHELF IS FULL");
        } else {
            if (front == -1) { 
                front = 0;
            }
            ele[++rear] = v;
        }
    }

    double popVal() {
        if (front == -1 || front > rear) { 
            return -999.99;
        } else {
            double temp = ele[front];
            front++; 
            return temp;
        }
    }

    void display() {
        if (front == -1 || front > rear) { 
            System.out.println("SHELF IS EMPTY");
        } else {
            for (int i = front; i <= rear; i++) { 
                System.out.print(ele[i] + " ");
            }
            System.out.println();
        }
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the limit of the Shelf");
        int n = sc.nextInt();
        Shelf I = new Shelf(n);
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
                        System.out.println("Shelf is Empty");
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
