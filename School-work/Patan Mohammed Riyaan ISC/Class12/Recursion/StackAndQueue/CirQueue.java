package Recursion.StackAndQueue;

import java.util.Scanner;

class CirQueue {
    int Q[];
    int cap;
    int front;
    int rear;

    public CirQueue(int n) {
        cap = n;
        Q = new int[cap];
        front = 0;
        rear = 0;
    }

    public void push(int v) {
        if (cap > 0) {
            Q[rear] = v;
            rear = (rear + 1) % Q.length;
            cap--;
        } else {
            System.out.println("QUEUE IS FULL");
        }
    }

    public int remove() {
        if (cap == Q.length)
            return -999;

        int temp = Q[front];
        front = (front + 1) % Q.length;
        cap++;

        if (front == rear) {
            front = 0;
            rear = 0;
            cap = Q.length;
        }

        return temp;
    }

    public void print() {
        if (cap == Q.length)
            System.out.println("QUEUE IS EMPTY");
        else {
            int index = front;
            for (int i = 1; i <= Q.length - cap; i++) {
                System.out.print(Q[index] + " ");
                index = (index + 1) % Q.length;
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("CIRCULAR QUEUE CAPACITY: ");
        int size = Integer.parseInt(in.nextLine());

        CirQueue obj = new CirQueue(size);

        while (true) {
            System.out.println("1. PUSH");
            System.out.println("2. POP");
            System.out.println("3. PRINT");
            System.out.print("ENTER YOUR CHOICE: ");
            int choice = Integer.parseInt(in.nextLine());

            switch (choice) {
                case 1:
                    System.out.print("ELEMENT TO BE PUSHED: ");
                    int elem = Integer.parseInt(in.nextLine());
                    obj.push(elem);
                    break;

                case 2:
                    elem = obj.remove();
                    if (elem == -999)
                        System.out.println("QUEUE IS EMPTY");
                    else
                        System.out.println(elem + " REMOVED");
                    break;

                case 3:
                    obj.print();
                    break;

                default:
                    System.out.println("BYE");
                    return;
            }
        }
    }
}
