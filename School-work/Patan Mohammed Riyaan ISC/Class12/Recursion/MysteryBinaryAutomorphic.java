package Recursion;
import java.util.*;
/**

 */
public class MysteryBinaryAutomorphic
{
    int check(int n){
        if(n <= 1) return 1;
        if(n%2 == 0)
            return 1 + check(n/2);
        else
            return 1 + check(n/2 + 1);
    }

    int Mystery(int num, int x, int y){
        if(num < 10) return num;
        else {
            int z = num%10;
            if(z % 2 == 0)
                return z*x + Mystery(num/10, x, y);
            else
                return z*y + Mystery(num/10, x, y);            
        }
    }
    /*
    The following is a function of class Armstrong. This recursive function calculates
    and returns the sum of the cubes of all the digits of num, where num is an integer
    data member of the class Armstrong.
    [A number is said to be Armstrong if the sum of the cubes of all its digits is equal
    to the original number].
    There are some places in the code marked by ?1?, ?2?,?3? which may be replaced
    by a statement/expression so, that the function works properly.
    public int sumOfPowers(int num)
    {
    if (num == 0)
    return ?1?;
    int digit = ?2?;
    return (int) Math.pow(digit, 3) + ?3?;
    }
     */
    static int x = 0;
    public int sumOfPowers(int num)
    {
        x = num;
    if (num == 0)
    return 0;
    int digit = num % 10;
    return (int) Math.pow(digit, 3) + sumOfPowers(num/10);
    }
}