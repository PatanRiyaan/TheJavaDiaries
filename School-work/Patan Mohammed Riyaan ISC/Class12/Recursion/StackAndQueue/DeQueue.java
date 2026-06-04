package Recursion.StackAndQueue;
import java.util.*;
/**
 
   */
public class DeQueue
{
    int a[] = new int[100];
    int lim, front, rear;
    DeQueue(int l){
        lim = l; front = rear = 0;
    }
    int popfront(){
        if(rear == -1 || front > rear){
            System.out.println("Overflow");
            return -999;
        }
        else{
            int temp = a[front];
            front++;
            return temp;
        }
    }
    public void addRear(int val){
        if(rear == lim) System.out.println("Overflow from rear");
        else{
            if(rear == -1) rear = 0;
            a[rear] = val;
            rear++;
        }
    }
    public void addFront(int val){
        if(rear != -1 && front > 0 && front <= rear){
            front--;
            a[front] = val;
        }
        else
            System.out.println("Overflow from the front end");
    }
    int poprear(){
        if(rear >= 0 && rear < lim){
            int temp = a[rear];
            rear--;
            return temp;
        }
        else{
            System.out.println("Underflow from rear end");
            return -999;
        }
    }
    void display(){
        for(int i = front; i <= rear; i++){
            System.out.print(a[i] + "\t");
        }
        System.out.println();
    }
    
    public static void main(){
        Scanner sc = new Scanner(System.in);
    }
}