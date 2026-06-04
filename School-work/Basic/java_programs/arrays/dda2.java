package arrays;
import java.util.*;
/**
 * Write a description of class dda2 here.
 *Wirte a java program to perform the following:
 *i) Accept a day number and the year, display the date in DD/MM/YY
 *  e.g., 64 year = 2023, date: March 04 2023
 *  e.g., 365, year 2020, date: 30th Dec, 2020
 *  a. check if leap year
 *  b. two aray, days of the month, and month array
 *  Accept no. of days and give the date of the next n days, months etc.
 *  
 * ii)Accept two strings. Sort the characters in the strings repsectiely, and check if they are ANAGRAM
 * An anagram is a word that can form length should be same
 * e.g., S1 = TAB - unsorted - ABT
 *       S2 = BAT - unsorted - ABT
 *       
 * iii) Accepta sentence and check find and print the characters that are repeating successively, ignore space;
 * succeeding, c, e repeating successively
 * @author (Patan Mohammed Riyaan)
 * @version (29.08.24)
 */
public class dda2
{
    static Scanner sc = new Scanner(System.in);
    public static void successive(){
        System.out.println("Enter a Sentence: ");
        String sent = sc.nextLine();
        int c = 0;
        String s = "";
        //Method one: String functions:
        for(int i = (sent.length()-1); i > 0; i--){
            char ch = sent.charAt(i);
            if(!Character.isWhitespace(ch)){
                //check if the word has successive elements;
                if(ch == sent.charAt(i - 1)){
                    s += ch + ", ";
                    c++;
                }

            }
        }   
        if(s.equals("")){
            System.out.println("No successively repeating elements!");
        }
        else
            System.out.println("The repeating successive elemnts are: " + s);
    }

    public static void anargam(){
        System.out.println("Enter two words: ");
        char s1[] = sc.next().toUpperCase().toCharArray();
        char s2[] = sc.next().toUpperCase().toCharArray();
        char t = ' ';
        String s = "", st = "";
        if(s1.length == s2.length){
            for(int i = 0; i < s1.length - 1; i++){
                for(int j = 0; j < s1.length - i - 1; j++){
                    if(s1[j] > s1[j+1]){
                        t = s1[j];
                        s1[j] = s1[j + 1];
                        s1[j + 1] = t;
                    }

                    if(s2[j] > s2[j+1]){
                        t = s2[j];
                        s2[j] = s2[j + 1];
                        s2[j + 1] = t;
                    }
                }
            }

            for(int i = 0; i < s1.length; i++){
                s += s1[i];
                st += s2[i];
            }
        }
        if(s.equals(st))
            System.out.println("An Anargam String!");
        else
            System.out.println("You might wanna try again!");
    }

    public static void calender(){
        System.out.print("Enter the number of days: ");
        int d = sc.nextInt();
        System.out.print("Enter the Year: ");
        int yr = sc.nextInt();
        //Month and Day arrays;
        String month[] = {"Jan", "Feb", "Mar", "Apr", "May", "Jun",
                "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"};
        int days[] =     {31, 28, 31, 30, 31, 30,
                31, 31, 30, 31, 30, 31};
        int sum = 365;
        if(yr%4 == 0){
            days[1]++;
            sum++;
        }

        int m = 0;
        if(d > sum){
            d = d - sum;
            yr++;
        }

        while(d > days[m]){
            d = d - days[m];
            m++;
        }
        System.out.println("---------------------------------");
        System.out.println(month[m] + " " + d + ", " + yr);

        System.out.print("Enter the nth day: ");
        int n = sc.nextInt();
        
        if(d > sum){
            d = d - sum;
            yr++;
        }

        if(m >= 11){
            m = m - 11;
            d = d - days[m];
            yr++;
        }
        d = d + n;
        while(d > days[m]){
            d = d - days[m];
            m++;
            if(yr%4 == 0){
                days[1]++;
                sum++;
            }
        }
        System.out.println("---------------------------------");
        System.out.println(month[m] + " " + d + ", " + yr);    
    }
}
