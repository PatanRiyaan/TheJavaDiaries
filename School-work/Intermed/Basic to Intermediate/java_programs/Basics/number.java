package java_programs.Basics;

import java.util.*;
/**
 * Question: (1) Determine whether a deficient, abundant or a prefect number.
 * A positive integer 'n' and it's positive divisors, 
 * e.g., n = 18; divisors => 1,2,3,6,9,18
 * Deficient if => sum of it's factors  < 2*n(the number)
 * Abundant if => sum of it's factors  > 2*n(the number)
 * Perfect if => sum of it's factors = 2*n(the number)
 * 
 * (2) Run a loop display all D,P,A between two ranges;
 * 
 * @author (Patan Moahmmed Riyaan)
 * @version (2.7.24)
 */
public class number
{
    static Scanner sc =  new Scanner(System.in);
    //method fordeficient number
    public static int def(int m){
        int sum = 0;
        for(int i = 1; i <= m; i++){
            if(m % i == 0)
                sum += i;
        }
        if(sum < (2*m))
            return sum;
        else
            return 0;
    }

    public static int per(int m){
        int sum = 0;
        for(int i = 1; i <= m; i++){
            if(m % i == 0)
                sum += i;
        }
        if(sum == (2*m))
            return sum;
        else
            return 0;
    }

    public static int abu(int m){
        int sum = 0;
        for(int i = 1; i <= m; i++){
            if(m % i == 0)
                sum += i;
        }
        if(sum > (2*m))
            return sum;
        else
            return 0;
    }

    public static int limit(int u, int l){
        String de = "";
        String ab = "";
        String pe = "";
        for(int i = l, j = 0; i <= u; i++, j++)//u = 10, l = 3 u- l + u = 7 + 3 = 10
        {
            if(def(i) != 0)
                de += i + " ";
            if(abu(i) != 0)
                ab += i + " ";
            if(per(i) != 0)
                pe += i + " ";
        }
        System.out.println("The Defective numbers are =>" + de);
            
        System.out.println("The Abundant numbers are => " + ab);
            
        System.out.println("The PERFECT numbers are => " + pe);
        return 1;
    }

    public static void main(){
        System.out.println("Enter the upper limit");
        int u = sc.nextInt();
        System.out.println("Enter the Lower limit");
        int l = sc.nextInt();

        System.out.println("Reults: ");
        int p =  limit(u, l);
    }
}
