package BounteousNature.PYQSCODE;
import java.util.*;
/**
 */
public class DeQueue
{
    int Q[], cap, front, rear;
    DeQueue(int n){
        cap = n;
        Q = new int[cap];
        front = rear = -1;
    }

    void pushFront(int v){
        if(front == 0 && rear == cap - 1 || front == rear + 1){
            System.out.println("OVERFLOW AT FRONT");
            return;
        }
        if(front == -1) front = rear = 0;
        else front = (front - 1 + cap) % cap;//backward direction
        Q[front] = v;
    }

    void pushRear(int v){
        if(front == 0 && rear == cap - 1 || front == rear + 1){
            System.out.println("OVERFLOW AT REAR");
            return;
        }
        if(front == -1) front = rear = 0;
        else rear = (rear + 1)%cap;//in forward direction
        Q[rear] = v;
    }

    int popFront(){
        if(front == -1)
            return -999;
        int ele = Q[front];
        if(front == rear) front = rear = -1;
        else
            front = (front + 1)%cap;//forward direction
        return ele;
    }
    int popRear(){
        if(rear == -1)
            return -999;
        int ele = Q[rear];
        if(front == rear) front = rear = -1;
        else
            rear = (rear - 1 + cap)%cap;//backward direction
        return ele;
    }
    void print(){
        if(front == -1){
            System.out.println("EMpty!"); return;
        }
        int i;
        for(i = front; i != rear; i = (i+1) % cap){
            System.out.print(Q[i] + " ");
        }
        System.out.println(Q[i]);
    }
}