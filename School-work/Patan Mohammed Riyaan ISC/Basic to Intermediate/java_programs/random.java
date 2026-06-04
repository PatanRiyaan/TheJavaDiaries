package java_programs;

import java.util.*;
/**
 * Question:  Generate Randoom numbers b/w 100 and 150 inclusive and exclusive
 *
 * @author (Patan Mohammed Riyaan)
 * @version (1.07.24)
 */
public class random
{
    public static int generate(int m, int n){
        int gen = 0;        
        System.out.println("The range is: ");
        for(int i = 1; i <= 10; i++){
            System.out.print((int) ((Math.random() * (n - m)) + m) + ((i == 10) ? ". \n" : ", ") ) ;// non inclusive

        }
        return 1;
    }
    static Scanner sc =  new Scanner(System.in);

    public static int generate1(int m, int n){
        int gen = 0;        
        System.out.println("The range is: ");
        for(int i = 1; i <= 10; i++){
            System.out.print((int) ((Math.random() * (n - m)) + m) + ((i == 10) ? ". \n" : ", ") ) ;// non inclusive

        }
        return 1;
    }

    public static int generate2(int m, int n){
        int gen = 0;        
        System.out.println("The range is: ");
        int u = 0, l = 0;
        outer: for(int i = 1; i <= 10; i++){
            int ran = (int) ((Math.random() * ((n) - (m + 1))) + (m+1));
            if(ran == m){
                u++;
            }
            if(ran == n){
                l++;
            }
            System.out.print(ran + ((i == 10) ? ". \n" : ", ") ) ;// non inclusive
        }
        if(u > 0 && l > 0)
            System.out.println("Both Upper and Lower case is inclusive");
        else if(u > 0 || l > 0)
            System.out.println("Either Upper or Lower case is inclusive");
        else
            System.out.println("Either Upper or Lower case is inclusive");

        return 1;
    }

    public static int generate3(int m, int n){
        int gen = 0;        
        System.out.println("The range is: ");
        outer: for(int i = 1; i <= 10; i++){
            int ran = (int) ((Math.random() * ((n - 1) - (m))) + (m+1));
            if(ran == m){
                System.out.println("*Upper Limit is inclusive => " + m + "* \t");
            }
            if(ran == n){
                System.out.println("*Lower Limit is inclusive => " + n  + "* \t");
            }
            System.out.print(ran + ((i == 10) ? ". \n" : ", ") ) ;// non inclusive

        }
        return 1;
    }

    public static void main(){
        System.out.println("The Upper range is: ");
        int m = sc.nextInt();

        System.out.println("The Lower range is: ");
        int n = sc.nextInt();

        System.out.println("The Reult ");
        int p = generate(m, n);
        System.out.println("---------------------------------");
        System.out.println("The Reult [two] ");
        p = generate2(m, n);
        System.out.println("---------------------------------");
        System.out.println("The Reult [Three] ");
        p = generate3(m, n);
        //System.out.println("The Reult [one inclusive,  other inclusive: if(1) then true] " + generate1(m, n));
    }
}
