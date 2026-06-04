package java_programs.Basics;

import java.util.*;
/**
 * 1> s = 1 - 4 + 9 - 16 + ... to n terms
 * logic: if(n % 2 ==0) add - else add +,
 *
 *2> s = 1+ 1+2 + 1+2+3 + 1+2+3+4 + n temrs
 *
 *3> Sum of the odd digits;
 * @author (Patan Mohammed Riyaan, Class 11A)
 * @version (27.6.24)
 */
public class np
{
    //universal scanner class
    static Scanner sc = new Scanner(System.in);

    public static int pattern(){
        int sum = 0, n = 0;
        System.out.println("Enter a number: ");
        n = sc.nextInt();
        for(int i = 1; i <= n; i ++){
            if(i % 2 == 0)
                sum -= (i * i);
            else
                sum += (i * i);
        }
        return sum;
    }

    public static int pattern1(){
        int sum = 0, n = 0; System.out.println("Enter a number: ");
        n = sc.nextInt();
        for(int i = 1; i <= n; i ++){
            for(int j = 1; j <= i; j++)
                sum += j;
        }
        return sum;
    }

    public static int digits(){
        int sum = 0, n = 0, d = 0, c = 0;
        System.out.println("Enter a number: ");
        n = sc.nextInt();
        //4 + 2 + 1 if n = 46271
        while(n > 0){
            d = n % 10;
            c++;
            if(c % 2 != 0)
                sum += d;
            n /= 10;
        }
        return sum;
    }

    public static void main(){
        System.out.println("The Result of the first pattern is: " + pattern());  
        System.out.println("The Result of the Second pattern is: " + pattern1());
        System.out.println("The Result of the Sum of the odd digits is: " + digits());
    }
}
