package java_programs.functions;
import java.util.*;
/**
 * 2 types, 1. Pre-defined nad User defined
 * Reusability - very importnat property.
 * 
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Digits
{
    int num, s, p;
    static Scanner sc = new Scanner(System.in);
    public Digits()//default constructor
    {
        s = 0;
        p = 0;
    }

    public Digits(int nx)//Parameterised constructor
    {
        num = nx;
    }

    void extraction(){
        p = 1;
        while(num != 0){
            int sd = num % 10;
            s += sd;
            p *= sd;
            num = num/10;
        }
    }

    void display(){
        System.out.println("The Sum of the digits: " + s);
        System.out.println("The Product of the digits: " + p);
    }

    public static void main(){
        System.out.print("Enter the number: ");
        int nx = sc.nextInt();
        Digits ob =  new Digits();
        Digits ob1 =  new Digits(nx);
        ob1.extraction();
        ob1.display();
    }
}
