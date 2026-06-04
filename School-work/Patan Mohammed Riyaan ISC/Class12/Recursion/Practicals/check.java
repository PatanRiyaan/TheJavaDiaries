package Recursion.Practicals;
import java.util.*;
public class check
{
    int Mystery(int num, int x, int y){
        if(num < 10) return num;
        else{
            int z = num % 10;
            if(z%2==0)
                return z*x + Mystery(num/10, x, y);
            else 
                return z*y + Mystery(num/10, x, y);
        }
    }
    //Calculates the automorphic number recursively.
    boolean num(int x){
        int a = 1; 
        for(int c = x; c > 0; c/=10)
            a*=10;//calculates the number of digits
        return (x*x % a) == x;
    }
    int num1(int x){
        int a = 1; 
        for(int c = x; c > 0; c/=10)
            a*=10;//calculates the number of digits
        return (x*x % a);
    }
    int magicfun(int m)
    {
        if(m == 0)
            return 0;
        else return magicfun(m/2) * 10 + (m%2);
    }
    int magicfun2(int m)
    {
        if(m == 0)
            return 0;
        else return magicfun(m/8) * 10 + (m%8);
    }
    
    
    int n;
    int l;
    public check(int nn){
        n = nn;
        l = String.valueOf(n).length();
    }
    public int sum_pow(int i){
        if(i < 10)
            return (int)Math.pow(i, l);
        return (int)Math.pow(i % 10, l) + sum_pow(i / 10);
    }
    public void isArmstrong(){
        if(n == sum_pow(n))
            System.out.println("ARMSTRONG NUMBER");
        else
            System.out.println("NOT AN ARMSTRONG NUMBER");
    }
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Enter the number: ");
        int num = Integer.parseInt(in.nextLine());
        check obj = new check(num);
        obj.isArmstrong();
    }
}