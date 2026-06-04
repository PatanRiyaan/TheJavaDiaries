package Recursion;
import java.util.Scanner;
class Register{
    String stud[];
    int cap;
    int top;
    public Register(int max){
        cap = max;
        if(cap > 100)
            cap = 100;
        stud = new String[cap];
        top = -1;
    }
    public void push(String n){
        if(top + 1 == cap)
            System.out.println("OVERFLOW");
        else{
            stud[++top] = n;
            System.out.println(n + " PUSHED");
        }
    }
    public String pop(){
        if(top == -1)
            return "$$";
        return stud[top--];
    }
    public void display(){
        if(top == -1)
            System.out.println("STACK EMPTY");
        else{
            for(int i = 0; i <= top; i++)
                System.out.println(stud[i]);
        }
    }
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Capacity: ");
        int cap = Integer.parseInt(in.nextLine());
        Register obj = new Register(cap);
        while(true){
            System.out.println("1. PUSH NAME");
            System.out.println("2. POP NAME");
            System.out.println("3. DISPLAY NAME");
            System.out.print("Enter your choice: ");
            int choice = Integer.parseInt(in.nextLine());
            switch(choice){
            case 1:
                System.out.print("Name to be pushed: ");
                String n = in.nextLine().toUpperCase();
                obj.push(n);
                break;
            case 2:
                n = obj.pop();
                if(n.equals("$$"))
                    System.out.println("UNDERFLOW");
                else
                    System.out.println(n + " POPPED");
                break;
            case 3:
                obj.display();
                break;
            default:
                System.out.println("Bye!");
                return;
            }
        }
    }
}