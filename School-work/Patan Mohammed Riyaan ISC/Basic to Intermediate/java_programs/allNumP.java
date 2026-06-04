package java_programs;

import java.util.*;
/**
 * 1. Prime Adam: e.g. 13^2 = 169, reverse of 13 = 31 whose sq = 961 therefore sqof 13 = reverse of sq of 31.
 * 2. GoldBach: e.g., Odd prime numbers which get addedd to give the even number, e.g., 8 = 5 + 3;
 * 3. Circular Prime: e.g, 131 => 311, 113 which are all prime!
 * 4. Prime and EMIRP: is Prime(), 
 * 5. Happy Number: 
 * 6. Automorphic number:
 * 7. Disarim Number:
 * 8. Unique Number
 * 9. Special NumberEulix Algorithm to find GCD or HCF
 * 10. Palindrome
 * 11. PrimePalindrome
 * 12. Consecutive Numbers
 * 13.Twin prime Number
 * 14. Deficinet, Abundant, Perfect Number
 * 15. Fibonacci Series
 * 16. Mersenne and Double Mersenne Number
 * 17. Evil Number
 * 
 * SERIES:
 * 1. 0,7,26,63...n
 * 2. 12, 123, 1234 ...n
 * 3. 1 + 9 + 28 ... n
 * 4. 0.3 = 3/10 0.33 33/100
 * 5. s = 1 - 4 + 9 - 16 + ... to n terms
 * 6. s = 1+ 1+2 + 1+2+3 + 1+2+3+4 + n terms
 * 7. Sum of the odd digits;
 * 
 * Pattern:
 * 
 * @author (Patan Mohammed Riyaan)
 * @version (15.07.24)
 */
public class allNumP
{
    //All Important Functions:
    //1. To check Prime
    private static boolean isPrime(int n){
        int c = 0;
        for(int i = 1; i <= n; i++){
            if(n % i == 0) c++;
        }
        return c == 2;
    }
    //2. To chek if it's an Adam number://13^2 = 31 ^ 2, i.e., 196 = rev(961)
    private static boolean isAdam(int n){
        int sq = n * n;
        int r = rev(sq);//169 = 961
        int r1 = rev((int)Math.sqrt(r));//31 = 13

        return r1 == n;//13 = 13
    }

    //Supplementary:
    //1. To Reverse Digit:
    private static int rev(int n){
        int rev = 0;
        while(n > 0){
            rev = rev*10 + (n % 10);
            n/=10;
        }
        return rev;
    } 
    //---------------------------------------

    //Programs Start from here!
    //Prime Adam Program =>
    public static void isPrimeAdam(int u, int l){
        int c = 0; //Get the frequency of them
        for(int n = l; n <= u; n++){
            if(isPrime(n)){
                if(isAdam(n)){
                    System.out.println(n + " "); 
                    c++;
                }
            }
        }
        System.out.println("\n are Prime Adam Numbers!");
        System.out.println("The Frequency Of the Number is => " + c);
    }

    //GoldBach Number
    public static boolean isGoldBach(int n){
        int c = 0;
        for(int i = 3; i <= n; i++){
            //as 1 is a compisite and 2 is an EVEN Prime Number
            if(isPrime(i) && isPrime(n - i)){
                System.out.println(i + " + " + (n - i) + " = "  + n);   
                c++;
            }
        }
        return c > 0;
    }

    //Circular Prime Number
    public static void cpn(int n){
        System.out.println("The Numbers are: ");
        int c = n; //copy of n;
        outer: while(isPrime(n)){
            String s = Integer.toString(n);
            int p = s.length(); 
            //e.g, 113 => substring = 13, charAt = 1, hence s = 131
            s = s.substring(1) + s.charAt(0);
            int x = Integer.valueOf(s);
            System.out.println(x + " ");
            if(c == x){
                break outer;
            }else n = x;//important step
        }
    }

}
