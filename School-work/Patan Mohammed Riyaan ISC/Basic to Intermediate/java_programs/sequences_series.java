package java_programs;

import java.util.*;
/**
 * Q: 1. 0,7,26,63...n
 * 2. 12, 123, 1234 ...n
 * 3. 1 + 9 + 28 ... n
 * 4. 0.3 = 3/10 0.33 33/100
 *
 * @author (Patan Mohammed Riyaan)
 * @version (5.07.24)
 */
public class sequences_series
{
    public static int one(int n){
        for(int i = 1; i <= n; i++){
            System.out.print( ((i * i * i) - 1) + ((i != n) ? "," : ".") );   
        }
        System.out.println();
        return 1;
    }

    public static int two(int n){
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= i; j++){
                if(j == 1 && i == 1)
                    continue;
                else
                    System.out.print(j);

            }
            if(i != 1)
                System.out.print(((i != n) ? "," : "."));
        }
        System.out.println();
        return 1;
    }

    public static int three(int n){
        for(int i = 1; i <= n; i++){
            if(i != 1)
                System.out.print( ((i * i * i) + 1) + ((i != n) ? ", " : ".") );  
            else
                System.out.print(1 + ", ");
        }
        System.out.println();
        return 1;
    }

    public static int four(int n){
        int c = 3, rem = 0;
        for(int i = 1; i <= n; i++){//0.3,0.33,0.3333
            rem = rem * 10 + c;//0*10 + 3 = 3; 30 + 3 = 33
            System.out.print(("0." + Integer.toString(rem)) + ((i != n) ? "," : ".") ); 
        }
        System.out.println();
        return 1;
    }

    public static boolean isPrime(int n){
        int c = 0;
        for(int i = 1; i <= n; i++){
            if(n % i == 0)
                c++;
        }
        if(c == 2)
            return true;
        else
            return false;
    }

    public static void twp(int n, int m){
        int a[] = new int[n];
        int c = 0, d = 0;
        for(int i = m; i <= n; i++){
            if(i != 2){
            while(isPrime(i)){
                a[c] = i;
                break;
            }
            c++;
        }
        }

        for(int i = 0; i < a.length; i++){
            for(int j = 0; j < a.length - 1; j++){
                if((a[j] - a[i]) == 2)
                    System.out.print("(" + a[i] + ", " + a[j] + ");");
            }
        }
        System.out.println();
    }

    public static void main(){
        sequences_series ob = new sequences_series();
    }
}
