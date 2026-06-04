package Recursion;
import java.util.*;
public class Disarium
{
    int num, size;
    Disarium(int n){ num = n; size = 0;}
    void countdigit(){size = (int)Math.log10(num) + 1;}
    int sumofdigits(int n, int p){
        if(n == 0)
            return 0;
        return sumofdigits(n/10, p-1) + (int)(Math.pow((n%10), p));
    }
    void check(){ System.out.println((sumofdigits(num, size) == num) ? ("Number: " + num +", is a Disarium") : ("Not A Disarium"));} 
    public static void main(){Scanner sc = new Scanner(System.in); System.out.println("Enter the number: "); int n = sc.nextInt(); Disarium ob = new Disarium(n); ob.countdigit(); ob.check();}
}
