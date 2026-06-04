package Recursion;
import java.util.*;
public class isPrime
{
    public int Prime(int x, int f){
        if(x < 2) return 0;
        if(x == f) return 1;
        if(x % f == 0) return 0;
        return Prime(x, f+1);
    }

    void isEmirp(int n){
        int temp = n;
        int rev = 0;
        while(temp != 0){
            rev = rev * 10 + temp % 10;
            temp /= 10;
        }

        if(Prime(n, 2) == 1){
            if(n == rev) {
                System.out.println("PRIME BUT PALINDROME");
            } else if(Prime(rev, 2) == 1){
                System.out.println("EMIRP NUMBER");
            } else {
                System.out.println("PRIME BUT NOT EMIRP");
            }
        } else {
            System.out.println("NOT A PRIME");
        }
    }
}