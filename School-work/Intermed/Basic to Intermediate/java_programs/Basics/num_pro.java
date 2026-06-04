package java_programs.Basics;

import java.util.*;
/**
 * Write a description of class number_programs here.
 * Gold Bach: 8 = 3 + 5
 * @author (Patan Mohammed Riyaan, Class 11 A)
 * @version (27.6.24)
 * new version: ()
 */
public class num_pro
{
    static Scanner sc = new Scanner(System.in);
    // to check if number is prime or noy
    private static boolean isPrime(int n){
        int c = 0;
        for(int i = 1; i <= n ; i++){
            if(n % i == 0)
                c++;

        }
        return c == 2;
    }

    private static String rotate(String s){
        return (s.substring(1) + s.charAt(0));
    }

    public static void isCPN(){
        //cpm 113, 311, 131.
        int n = 0;
        System.out.println("Enter the number: ");
        n = sc.nextInt();
        //113 => 311 => 

        System.out.println("The Numbers are => ");
        int c2 = n;
        outer: while(isPrime(n)){
            String s = Integer.toString(n);
            int p = s.length();
            int x = Integer.valueOf(rotate(s));
            System.out.print(x + " ");
            if(c2 == x)
                break outer;
            else
                n = x;
        }
    }

    public static boolean isGoldBach(int m){
        int sum = 0, c = 0;
        for(int i = 3; i <= m; i++){
            if(isPrime(i) && isPrime(m - i)){
                System.out.println(i + " + " + (m - i) + " = "  + m);
                c++;
            }
        }
        return c > 0;
    }

    private static int rev(int n){
        int rev = 0;
        while(n > 0){
            rev = rev*10 + (n % 10);
            n/=10;
        }
        return rev;
    }
    
    private static boolean isAdam(int n){
        int sq = n * n;
        int rev_sq = rev(sq);//169 -> 961       
        return rev_sq == (int)(Math.pow(rev(n), 2));//961 = 31*31
    }
    
    public static boolean isPrimeAdam(int m, int n){
        int u = (Math.max(m,n)); 
        int l = (Math.min(m,n));
        int c = 0;
        System.out.println("The Prime Adam Numbers are: ");
        for(int i = l; i <= u; i++){
            if(isAdam(i)){
                if(isPrime(i)){
                    System.out.print(i + " ");
                    c++;
                }
            }
        }
        System.out.println();
        System.out.println("The Frequency of Prime-Adam Number is " + c);
        return c > 0;
    }
}
