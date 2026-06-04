package Recursion;


/**
 * Write a description of class DecToOct here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class DecToOct
{
    int oct = 0;
    int dectooct(int n){
        if(n == 0) return 0;
        else return (n%8) + 10 * dectooct(n/8);
    }
    void decioct(int n){
        if(n > 0){
        int d = n%8;
        decioct(n/8);
        oct = oct * 10+d;
    }
    System.out.println(oct);
    }
}
