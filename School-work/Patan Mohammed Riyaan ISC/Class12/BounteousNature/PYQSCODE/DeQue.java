package BounteousNature.PYQSCODE;
import java.util.*;
//Java Program
class Deque {
    static final int SIZE = 5;
    static int deque[] = new int[SIZE];
    static int front = -1, rear = -1;
    // Check if the deque is full
    static boolean isFull() {
        return (front == 0 && rear == SIZE - 1) || (front == rear + 1);
    }
    // Check if the deque is empty
    static boolean isEmpty() {
        if (front == -1) return true;
        return false;
    }
    // Insert element at the front
    static void push_front(int element) {
        if (isFull()) System.out.println("Deque is full");
        if(isEmpty()) {
            front = rear = 0;
        }else {
            front = (front - 1 + SIZE) % SIZE;
        }
        deque[front] = element;
        System.out.println("Inserted -> " + element);
    }
    // Insert element at the back
    static void push_back(int element) {
        if (isFull()) System.out.println("Deque is full");
        else {
            if (front == -1) front = 0;
            // if (rear == SIZE - 1) rear = 0;
            // else rear = rear + 1;
            rear = (rear+1) % SIZE;//equivalent to above expression
            deque[rear] = element;
            System.out.println("Inserted -> " + element);
        }
    }

    static void display() {
        int i = front;
        if (isEmpty()) System.out.println("Empty Deque");
        else {
            System.out.print("Elements -> ");
            for (i = front; i != rear; i = (i + 1) % SIZE) {
                System.out.print(deque[i] + " ");
            }
            System.out.print(deque[i]);
        }
    }
    // Remove element from the front
    static void pop_front() {
        if (isEmpty()) System.out.println("Deque is empty");
        else {
            System.out.println("Deleted from front -> " + deque[front]);
            if (front == rear) front = rear = -1;
            else front = (front + 1) % SIZE;
        }
    }
    // Remove element from the back
    static void pop_back() {
        if (isEmpty()) System.out.println("Deque is empty");
        else {
            System.out.println("Deleted from back -> " + deque[rear]);
            if (front == rear) front = rear = -1;
            else rear = (rear + 1) % SIZE;
        }
    }
}
public class DeQue{
    public static void main(String[] args) {
        Deque deque = new Deque();
        deque.display();
    }
}