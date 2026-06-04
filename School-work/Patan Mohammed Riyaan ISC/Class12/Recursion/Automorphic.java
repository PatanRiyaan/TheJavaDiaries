package Recursion;


/**
 * Write a description of class Automorphic here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Automorphic
{
    boolean num(int x){
        int a = 1;
        for(int c = x; c > 0; c/=10) a*=10;
        return x*x % a == x;
    }
}