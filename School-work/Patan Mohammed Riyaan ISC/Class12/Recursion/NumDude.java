package Recursion;
import java.util.*;
public class NumDude
{
    int num;
    NumDude(){num = 0;}
    void input(){Scanner sc = new Scanner(System.in); System.out.println("Enter a positive Integer: "); num = sc.nextInt();}
    int sumDigits(int x){ return ((x == 0) ? 0 : (x % 10 + sumDigits(x/10)));}
    void isDude(){ int n = sumDigits(num); System.out.println((n*n*n == num) ? ("Number: " + num + ", is a Dudency Number") : ("Number is not a dudeney number"));}
    public static void main(String args[]){ NumDude ob = new NumDude(); ob.input(); ob.isDude();}
}
