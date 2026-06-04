package java_programs.Basics;

import java.util.*;
/**
 * Performs Binry Arith,ethics
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class bin_arth
{
    static Scanner sc = new Scanner(System.in);

    public static int binadd(String m, String n){
        int p = 0;
        
        return p; 
    }

    public static int binsub(String m, String n){return 0;}

    public static int binmul(String m, String n){return 0;}

    public static int bindiv(String m, String n){return 0;}

    public static int math(){
        System.out.println("Select the MATH FUNCTION: ");
        System.out.println("a for addition");
        System.out.println("s for substraction");
        System.out.println("m for multiplication");
        System.out.println("d for division");
        int am = 0; //aftermath
        char c = ' '; //chice
        System.out.println("Enter Your Numbers: ");
        System.out.println("Your First value => "); String m = sc.nextLine();
        System.out.println("Your Second value => "); String n = sc.nextLine();
        switch(c){
            case 'a':
                binadd(m, n);
                break;
            case 's':
                binsub(m, n);
                break;
            case 'm':
                binmul(m, n);
                break;
            case 'd':
                bindiv(m, n);
                break;
            default: System.out.println("Please Enter a Valid Choice!");
        }
        return am;
    }
}
