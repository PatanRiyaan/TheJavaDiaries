package java_programs.Basics;

import java.util.*;
/**
 * Write a description of class loop here.
 *
 * @author (Patan Mohammed Riyaan)
 * @version (9.7.24)
 */
public class loop
{
    static Scanner sc= new Scanner(System.in);
    public static void one(){
        for(int i = 0; i <= 4; i++){
            String s = Integer.toString((int)Math.pow(11, i));
            for(int j = 0; j <= i; j++){
                System.out.print(s.charAt(j) + " ");
            }
            System.out.println();
        }
    }
    
    public static void two(){
        int m = 5;
        for(int i = 0; i < 5; i++){
            String s = Integer.toString((int)Math.pow(11, i));
            for(int j = 0; j <= m; j++)
                System.out.print(" ");
            for(int k = 0; k <= i; k++)
                System.out.print(s.charAt(k) + " ");
            System.out.println();
            m--;
        }
    }
}
