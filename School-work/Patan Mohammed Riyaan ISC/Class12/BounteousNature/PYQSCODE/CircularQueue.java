package BounteousNature.PYQSCODE;
import java.util.*;
public class CircularQueue
{
    //Circualr Queue follows First in First Out Principle
    int q[];
    int cap, front, rear;
    CircularQueue(int n){
        cap = n;
        q = new int[cap];
        front = rear = -1;
    }
    boolean isFull(){
        return (front == rear+1 || front == 0 && rear == cap-1);
    }
    boolean isEmpty(){
        return front == -1 && rear == -1;
    }
    void insEle(int val){//elements inserted at rear index
        System.out.println("Called insEle");
        if(isFull()){
            System.out.println("Circular Queue is full!");
            return;
        }
        if(front == -1) front = 0;
        rear = (rear + 1)%cap;//we remove +1 in the condition when f = r = 0
        q[rear] = val;
        System.out.println("Inserted Element! " + val + ", at index: " + rear);
    }
    int delEle(){//elements deleted from the front index
        System.out.println("Called DelEle");
        if(isEmpty()){
            System.out.println("Circular Queue is Empty!");
            return -999;
        }
        int ele = q[front];
        //but what if I want to remove when the first element is entered, i.e., front = rear
        if(front == rear)
            front = rear = -1;
        else //normal case
            front = (front + 1) % cap;
        return ele;
    }
    void display(){
        System.out.println("Called Display");
        if(isEmpty()){
            System.out.println("Empty Boss!");
            return;
        }
        int i;
        for(i = front; i!=rear; i= (i+1) % cap)
            System.out.print(q[i] + " || ");
        System.out.println(q[i]);
        System.out.println("Rear: " + rear);
        
    }
}