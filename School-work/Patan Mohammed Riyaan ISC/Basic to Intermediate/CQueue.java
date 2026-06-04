
/**
 * Write a description of class Cqueue here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class CQueue
{
    int SIZE = 5;
    int front,rear;
    int items[] = new int[SIZE];
    
    CQueue(){
        front = -1;
        rear = -1;
    }
    
    //Check if the queue is full
    boolean isFull(){
        return (front == 0 && rear == SIZE -1 || front == rear+1);
    }
    
    boolean isEmpty(){
        return (front == -1);
    }
    
    //Adding an element
    void enQueue(int element){
        if(isFull()){
            System.out.println("Queue is full");
        } else
        {
            if(front == -1) front  = 0;
            //if(front >= rear) front = rear;
            rear = (rear+1) % SIZE;
            items[rear] = element;
            System.out.println("Inserted: " + element);
        }
    }
    
    //Removing an element
    int deQueue(){
        int element;
        if(isEmpty()){
            System.out.println("Queue is Empty");
            return (-1);
        }
        else{
            element = items[front];
            if(front == rear){
                front = -1;
                rear = -1;
            }//Q has only one element, so we can reset the queue after deliting it
            else{
                front = (front+1)%SIZE;
            }
            return element;
        }
    }
    
    void display(){
        int i;
        if(isEmpty()){
            System.out.println("Empty Queue");
        }else{
            System.out.println("Front => "+ front);
            System.out.println("Items =>");
            for(i = front; i!=rear; i = (i+1)%SIZE)
            System.out.print(items[i] + " ");
            System.out.println();//items[i]
            System.out.println("Rear ->" + rear);
        }
    }
    
    public static void main(){
        CQueue q = new CQueue();
        
        q.deQueue();
        
        q.enQueue(17);
        q.enQueue(27);
        q.enQueue(31);
        q.enQueue(41);
        q.enQueue(15);
        // Fails to enquenue because front ==0 && rear == SIZE-1
        q.enQueue(6);
        
        q.display();
        int elem=q.deQueue();
        if(elem !=-1)
        {
            System.out.println("Deleted Element is " + elem);
        }
        q.display();
        q.enQueue(7);
        q.display();
        // Fails to enquene because fornt == rear +1
        q.enQueue(8);
        elem = q.deQueue();
        if(elem !=-1)
            System.out.println("Deleted Element is " + elem);
        q.enQueue(8);
        q.display();
    }
}
