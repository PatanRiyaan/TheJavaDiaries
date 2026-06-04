package java_programs.Basics;

import java.util.*;
/**
 * @author (Patan Mohammed Riyaan)
 * @version (a version number or a date)
 */
public class numsys
{
    static Scanner sc = new Scanner(System.in);

    private static int rev(int n){
        int rev = 0;
        while(n > 0){
            rev = rev * 10 + (n % 10);
            n/=10;
        }
        return rev;
    }

    private static String rev(String s){
        String rev = "";
        for(int i = s.length()-1; i >= 0; i--){
            rev += s.charAt(i);        
        }
        return rev;
    }

    public static int toBin(int n){
        int rem = 0;
        while(n > 0){
            rem = rem * 10 + (n % 2);          
            n /= 2;
        }
        return rev(rem);
    }

    static int toOct(int n){
        int rem = 0;
        while(n > 0){
            rem = rem * 10 + (n % 8);
            n/=8;
        }
        return rev(rem);    
    }

    static String toHexD(int n){
        String hd = "ABCDEF";
        String s = ""; int c = 0;
        while(n > 0){
            c = n % 16;
            if(c > 9){
                s += hd.charAt(c - 10);
            } else
                s += c;
            n/=16;
        }
        return rev(s);
    }
    //To convert Bin to Decimal to Oct to Hex and viceversa
    static void numberSystem(int n){
        //Step one convert to Binary
        System.out.println("Binary Form => (" + toBin(n) + ") to the base 2");
        //Step two to convert to Octal
        System.out.println("Octal Form => (" + toOct(n) + ") to the base 8");
        //Step three convert to Hexa-Decimal
        System.out.println("Hexa-decimal Form => (" + toHexD(n) + ") to the base 16");
    }

}
