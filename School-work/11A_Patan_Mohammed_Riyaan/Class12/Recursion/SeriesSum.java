package Recursion;
import java.util.*;
public class SeriesSum
{
    int x, n;
    double sum;
    SeriesSum(){ x = 0; n = 0;}

    SeriesSum(int xx, int yy){this(); x = xx; n = yy;}

    double FindFact(int m){ if(m ==0) return 1; return FindFact(m-1)*m;}

    double FindPower(int x, int y){ if(y == 1) return x; return FindPower(x, y-1) * x;}
    // number of terms from 1 till n;
    void calculate(){
        int k = 2;
        for(int i = 1; i <= n; i++){
            sum += (double)(FindPower(x, (k)) / FindFact(k - 1));
            k+=2;
        }
    }

    void display(){ System.out.println("The sum of the series is: " + sum);}

    public static void main(){ Scanner sc = new Scanner(System.in); 
        System.out.println("Enter 'x': "); 
        int xx = sc.nextInt();   
        System.out.println("Enter 'n': "); int yy = sc.nextInt();
        SeriesSum ob = new SeriesSum(xx, yy); 
        ob.calculate(); 
        ob.display();
    }
}
