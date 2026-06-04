package java_programs.functions;
import java.util.*;
/**
 * 2. Triangular Number: If the number is formed by adition of consecutive integers.
 * e.g, 1+2 = 3, 1+2+3 = 6;1+2+3+4 = 10; 1+2+3+4+5 = 15; 
 * 3, 6, 10, 15
 * Wite a program to display all the triangualr numbers from 3 to n... n - input from the user
 * Armstong - like Numbers:  is very important for boards, tricky
 * default constructor, void accept, void calcualte, and void display();
 * @author (Patan Mohammed Riyaan)
 * @version (a version number or a date)
 */
public class TriangularNumber
{
    int n;
    static Scanner sc = new Scanner(System.in);
    TriangularNumber(){
        n = 0;
    }

    void accept(){
        System.out.println("Enter the number n");
        n = sc.nextInt();
    }

    void findConsecutive(int n)
    {
        // note that we don't ever have to sum numbers > ceil(n/2)
        int start = 1;
        int end = (n + 1) / 2;//(16/2) = 8
        int sum = 0;
        for (int i = start; i <= end; i++){
            sum = sum + i;
            if (sum == n){
                // found consecutive numbers & printing them
                for (int j = start; j <= i; j++)
                    System.out.print(j + ((j == i) ? "" :" + "));
                System.out.print( " = " + n);
                System.out.println();
                break;
            }
            if (sum > n)
                break;
        }
        sum = 0;
    }

    void display(){
        for(int i = 3; i <= n; i++){
            findConsecutive(i);
        }
    }

    public static void main(){
        TriangularNumber ob = new TriangularNumber();
        ob.accept();
        ob.display();        
    }

}
