package java_programs.functions;
//Function and Constructors
import java.util.*;
/**
 * Data Memebers:
 * n - to store an integer number
 * r - to store an integer number
 * F - to store the result of the function in DECIMAL
 * 
 * Memeber Functions
 * Function(): Default constructor
 * void readNum(): to accept the values for 'r' and 'n';
 * int(note the data type) factorial (int d): to find the factorial of d;
 * void show(): to display the value of F from the above relation
 * by invoking the function int factorial(int)
 * 
 * Relation: F = nCr = n! / (r! * (n-r)!)
 *
 * @author (Patan Mohammed Riyaan)
 * @version (22-10-24)
 */
public class Function
{
    static int n, r;
    static float F;
    static Scanner sc = new Scanner(System.in);
    public Function(){
        n = 0; r = 0; F = 0.0f;
    }

    void readNum(){
        System.out.println("Enter the number n: ");
        n = sc.nextInt();
        System.out.println("Enter the number r: ");
        r = sc.nextInt();
    }

    int factorial(int d){
        int f = 1;
        for(int i = 1; i <= d; i++){
            f *= i;
        }
        return f;
    }

    void show(){
        System.out.println("The Facotrial is: F = " + (int)F);
    }

    public static void main(){
        Function ob = new Function();
        ob.readNum();
        F = ob.factorial(n) / (ob.factorial(r) * ob.factorial(n-r));
        
        ob.show();
    }
}
