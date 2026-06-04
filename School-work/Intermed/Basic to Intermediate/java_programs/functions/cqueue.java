package java_programs.functions;
import java.util.Scanner;

public class cqueue {

    static final int max = 6;
    static int[] queue = new int[max];  // Array to hold the queue
    static int front = -1;
    static int rear = -1;

    // Function to insert an element in the circular queue
    public static void enqueue(int element) {
        if (front == -1 && rear == -1) {
            front = 0;
            rear = 0;
            queue[rear] = element;
        } else if ((rear + 1) % max == front) {  // Condition to check if queue is full
            System.out.println("Queue is overflow..");
        } else {
            rear = (rear + 1) % max;  // Increment the rear pointer
            queue[rear] = element;    // Assigning a value to the queue at the rear position
        }
    }

    // Function to delete an element from the queue
    public static void dequeue() {
        if (front == -1 && rear == -1) {  // Condition to check if queue is empty
            System.out.println("\nQueue is underflow..");
        } else if (front == rear) {  // Only one element in the queue
            System.out.println("\nThe dequeued element is " + queue[front]);
            front = -1;
            rear = -1;
        } else {
            System.out.println("\nThe dequeued element is " + queue[front]);
            front = (front + 1) % max;  // Increment the front pointer
        }
    }

    // Function to display the elements of the queue
    public static void display() {
        if (front == -1 && rear == -1) {
            System.out.println("\nQueue is empty..");
        } else {
            System.out.println("\nElements in the Queue are:");
            int i = front;
            while (i != rear) {
                System.out.print(queue[i] + ", ");
                i = (i + 1) % max;
            }
            System.out.println(queue[rear]);  // Print the last element (rear)
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice = 1;
        int x;

        while (choice != 0) {
            System.out.println("\nPress 1: Insert an element");
            System.out.println("Press 2: Delete an element");
            System.out.println("Press 3: Display the elements");
            System.out.println("Press 0: Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter the element to be inserted: ");
                    x = scanner.nextInt();
                    enqueue(x);
                    break;

                case 2:
                    dequeue();
                    break;

                case 3:
                    display();
                    break;

                case 0:
                    System.out.println("Exiting the program...");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }

        scanner.close();  // Close the scanner
    }
}
