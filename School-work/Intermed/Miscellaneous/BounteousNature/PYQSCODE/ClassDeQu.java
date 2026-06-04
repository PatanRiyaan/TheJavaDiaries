package BounteousNature.PYQSCODE;

public class ClassDeQu
{
    static final int SIZE = 5;
    static int deque[] = new int[SIZE];
    static int front = -1, rear = -1;
    // Insert element at the front
    static void push_front(int element) {
        if(rear == -1 && front > 0 && front <= rear){
            deque[--front] = element;
        }
        else System.out.println("Overflow from the front end.");
    }
    // Insert element at the back
    static void push_back(int element) {
        if(rear == SIZE)
            System.out.println("Overflow from rear");
        else{
            if(rear == -1) rear = 0;
            deque[rear++] = element;
        }
    }

    static void display() {
        int i = front;
        if (front == -1) System.out.println("Empty Deque");
        else {
            System.out.print("Elements -> ");
            for (i = front; i != rear; i = (i + 1) % SIZE) {
                System.out.print(deque[i] + " ");
            }
            System.out.print(deque[i]);
        }
    }
    // Remove element from the front
    static int pop_front() {
        if(rear == -1 || front > rear){
            System.out.println("Overflow"); return -999;
        }
        return deque[front++];
    }
    // Remove element from the back
    static int pop_back() {
        if(rear >= 0 && rear < SIZE)
            return deque[rear--];
        System.out.println("UNDERFLOW from rear end");
        return -999;
    }
}