package BounteousNature.PYQSCODE;
import java.util.*;
/**
Question 9
A circular queue is a linear data structure that allows data insertion at the rear and removal
from the front, with the rear end connected to the front end forming a circular arrangement.
The details of the members of the class are given below:
Class name : CirQueue
Data members/instance
variables:
Q[ ] : array to hold integer values
cap : maximum capacity of the circular queue
front : to point the index of the front
rear : to point the index of the rear
Methods/Member functions:
CirQueue(int n) : constructor to initialise cap = n, front = 0 and
rear = 0
void push(int v) : to add integers from the rear index if
possible else display the message "QUEUE
IS FULL"
int remove( ) : to remove and return the integer from front
if any, else return ?999
void print( ) : to display the elements of the circular queue
in the order of front to rear
(i) Specify the class CirQueue giving the details of the functions void push(int) and int
remove( ). Assume that the other functions have been defined.
The main( ) function and algorithm need NOT be written.
[4]
(ii) State one application of a circular queue.
   */
public class CirQueue
{
    int Q[], cap, front, rear;
    CirQueue(int n){
        cap = n; 
        Q = new int[cap];
        for(int i = 0; i < cap; i++) Q[i] = 0;
        front = rear = -1;
    }
    void push(int v){
        //if queue is full
        if(front == rear + 1 || front == 0 && rear == cap - 1){
            System.out.println("QUEUE IS FULL");
            return;
        }
        if(front == -1) front = 0;
        rear = (rear+1) % cap;
        Q[rear] = v;
    }
    int remove(){
        //empty
        if(front == -1 && rear == -1){
            System.out.println("QUEUE IS EMPTY");
            return -999;
        }
        int ele = Q[front];
        if(front == rear)
            front = rear = -1;
        else front = (front + 1) % cap;
        return ele;
    }
    void print(){
        if(front == -1 && rear == -1){
            System.out.println("Empty");
            return;
        }
        int i;
        for(i = front; i!=rear; i = (i + 1)%cap)
            System.out.print(Q[i] + " ");
        System.out.println(Q[i]);
    }
}