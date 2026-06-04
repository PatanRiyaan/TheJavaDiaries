package java_programs;

import java.util.*;
/**
 * Write a description of class iupac here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class iupac
{
    static Scanner sc = new Scanner(System.in);

    public static int rev(int n){
        int c = n, rem = 0;
        while(c > 0){
            int d = c % 10;
            rem = rem * 10 + d;
            c/=10;
        }
        n = rem;
        return n;
    }

    public static String names(int n){
        String s = "", copy = "";
        String st[] = {"nil", "unn", "bi", "tri", "quad", "pent", "hex", "sept", "oct", "enn"};
        int d = 0, c = 0;
        c = n;
        int p = (String.valueOf(n)).length();
        if(n == 100){
            s = "unnnilnil";
        }
        if(n > 100 && n < 119){
            n = rev(n);
            while(n > 0){
                d = n % 10;//102 2
                s += st[d];
                n/=10;
            }
            if(s.endsWith("i")){
                p = s.length();
                s = s.substring(0, (p-1));
                System.out.println(s);
                s = s + "ium";
            }else{

                s = s + "ium";
            }
        }
        else{

            System.out.println("Enter between 100 nad 118 as Periodic table has only 118 elements");
        }
        return s;
    }
}
