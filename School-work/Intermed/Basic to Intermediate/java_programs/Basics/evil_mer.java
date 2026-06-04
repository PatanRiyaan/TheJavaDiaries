package java_programs.Basics;

import java.util.*;
/**
 * //Accept a number and check evil number or not...
 * //If binary format has even number of 1's
 * 
 * // Mersenne Number are those numbers whic are 1 less than the power of 2 2^n - 1; Double Mersenne numbers are in the form 2^(2^n -1);
 * //eg 1, 7. 127. 32767
 * @author (your name)
 * @version (a version number or a date)
 */
public class evil_mer
{

    private static int binary(int n){
        int rem = 0;
        while(n != 0){
            rem = rem*10 + (n%2);
            n /= 2;
        }
        System.out.println("Binary form =>" + rem);
        return rem;
    }

    //eg 1111 even number of 1's
    public static int evil(int n){
        int b = binary(n), c = 0;
        String s = Integer.toString(b);
        int p = s.length();

        for(int i = 0; i < p; i++){
            if(s.charAt(i) == '1')
                c++;
        }

        if(c % 2 == 0){
            System.out.println(n + " is a evil number");
            return n;
        }
        else{
            System.out.println("Not a Evil Number");
            return 0;
        }
    }
    
    private static int loop(int n){
        System.out.println("Mersenne Numbers = >");
        int p = 0, d = 0;
        for(int i = 1; i <= n ; i++){
            p = (int)Math.pow(2, i) - 1;
            System.out.print(p + " ");
        }
        System.out.println();
        
        System.out.println("Double Mersenne Numbers = >");
        for(int i = 1; i <= n ; i++){
            p = (int)Math.pow(2, i) - 1;
            d = (int)Math.pow(2, p) - 1;
            System.out.print(d + " ");
        }
        
        return 1; 
    }
    
    public static int mersenne(int n){
        System.out.println("the upper limit:" + n);
        loop(n);
        return 1;
    }
}
