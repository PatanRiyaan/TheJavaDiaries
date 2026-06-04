import java.util.*;
/**
Holder is a kind of data structure which can store elements with the restriction that an element 
can be added from the rear end and removed from the front end only.

Class name: Holder

Data members/instance variables:
q[]: array to hold integers
cap: maximum capacity of the holder
front: to point the index of the front end
rear: to point the index of the rear end

Methods/Member functions:
Holder(int n): constructor to initialize cap = n, front = 0 and rear = 0
void addInt(int v): to add integers in the holder at the rear end if possible, otherwise display the message "HOLDER IS FULL"
int removeInt(): removes and returns the integers from the front end of the holder if any, else returns -999
void show(): displays the elements of the holder

(i) Specify the class Holder giving details of the function void addInt(int) and int removeInt(). 
Assume that the other functions have been defined.
 */
public class Holder
{
    int q[], cap, front, rear;
    Holder(int n)
    {
        cap = n; front = rear = -1;
        q = new int[cap];
    }

    void addInt(int v)
    {
        if(rear == cap-1)   System.out.println("HOLDER IS FULL");
        else if(front == -1)
        {
            front = 0;  q[++rear] = v;
        }
        else q[++rear] = v;
    }

    int removeInt()
    {
        if(front == rear+1) return -999;
        else return q[front++];
    }

    void show()
    {
        System.out.println("The Holder contains: ");
        for(int i = front; i <= rear; i++) System.out.print(q[i] + "...");
        System.out.println();
    }

    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Please enter the capacity of the holder: ");
        int n = sc.nextInt();
        Holder ob = new Holder(n);
        boolean t = true;
        while(t)
        {
            System.out.println("Enter 1 - to add an element in the queue");
            System.out.println("Enter 2 - to remove an element in the queue");
            System.out.println("Enter 0 - to exit");
            int c = sc.nextInt();

            switch(c)
            {
                case 1:
                    System.out.println("Please enter the number to be inserted: ");
                    int v = sc.nextInt();
                    ob.addInt(v);
                    ob.show();
                    break;
                case 2: 
                    int res = ob.removeInt();
                    System.out.println((res == -999) ? ("Holder is empty") : ("Removed element: " + res));
                    break;
                default:
                    t = false;
            }
        }
    }
}
