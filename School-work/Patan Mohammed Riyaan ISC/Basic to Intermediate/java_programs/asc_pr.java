package java_programs;

import java.util.*;
/**
 * WAP to accpet a word and print the characters of the word in ascending order
 *
 * @author (Patan mohammed Riyaan)
 * @version (16.07.24)
 */
public class asc_pr
{
    public static String asc(String s){
        String asc_s = "";
        //Approach One: Using Arrays:
        String s1[] = new String[s.length()];
        String t = "";
        for(int i = 0; i < s.length(); i++){
            s1[i] = s.charAt(i) + "";
            System.out.print(s1[i] + " ");
        }

        for(int i = 0; i < s1.length; i++){
            for(int j = i + 1; j < s1.length-1; j++){
                if(s1[i].compareTo(s1[j]) > 0){
                    t = s1[i];
                    s1[i] = s1[j];
                    s1[j] = t;
                }
            }
        }

        for(int i = 0; i < s1.length; i++){
            System.out.print(s1[i] + "  ");
            asc_s += s1[i];
        } System.out.println();

        System.out.println("The Output of First Approach => " + asc_s);
        asc_s = "";        
        //Second Approach
        s = s.toLowerCase();
        for(int i = 97; i <= 120; i++){
            for(int j = 0; j < s.length(); j++){
                if((int)(s.charAt(j)) == i){
                    System.out.print(s.charAt(j));
                    asc_s += s.charAt(j);
                }
            }
        }

        System.out.println("The Output of Second Approach => " + asc_s);
        
        //Third Approach
        
        return asc_s;
    }
}
