package BounteousNature.PYQSCODE;

class MerryGoRound
{
    int q[];
    int cap, front, rear;

    MerryGoRound(int n)
    {
        cap = n;
        q = new int[cap];
        front = rear = -1;
    }

    void add(int val)
    {
        if((front == 0 && rear == cap - 1) || (front == rear + 1))//condition  for full
            System.out.println("QUEUE IS FULL");
        else
        {
            if(front == -1) front = 0;//When adding the element for the first time.
            rear = (rear + 1) % cap;
            q[rear] = val;
        }
    }

    int remove()
    {
        int ele;
        if(front == -1)
            return -999;
        else
        {
            ele = q[front];
            if(front == rear)
                front = rear = -1;
            else
                front = (front + 1) % cap;
            return ele;
        }
    }

    void display()
    {
        int i;
        if(front == -1)
        {
            System.out.println("QUEUE IS EMPTY");
        }
        else
        {
            for(i = front; i != rear; i = (i + 1) % cap)
                System.out.print(q[i] + " ");
            System.out.println(q[i]); // prints rear
        }
    }
}
