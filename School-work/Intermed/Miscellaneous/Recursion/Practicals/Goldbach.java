package Recursion.Practicals;


/**
 * Write a description of class GoldBach here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
import java.util.Scanner;
class Goldbach{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("N = ");
        int n = Integer.parseInt(in.nextLine());
        if(n > 50 || n % 2 != 0){
            System.out.println("INVALID INPUT");
            return;
        }
        int i = 3;
        while(i <= (n - i)){
            if(isPrime(i) && isPrime(n - i))
                System.out.println(i + ", " + (n - i));
            i++;
        }
    }
    public static boolean isPrime(int n){
        int f = 0;
        for(int i = 1; i <= n; i++){
            if(n % i == 0)
                f++;
        }
        return f == 2;
    }
}