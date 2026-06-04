package java_programs.arrays;
import java.util.*;
/**
 * Accept a long number, count and display the frequency of it digits.
 *
 * @author (Patan Mohammed Riyaan)
 * @version (5.08.24)
 */
public class p
{
    public static void main(){
        Scanner sc = new Scanner(System.in);
        long num;
        System.out.println("Enter a number: ");
        num = sc.nextLong();
        String n = String.valueOf(num);
        long d = 0, r = 0, c = num;
        for(int i = 0; i < n.length(); i++){
            for(int j = 0; j < n.length(); j++){
                d = c % 10;
                if(i == d)  r++;
                c/=10;
            }
            if(r != 0)
                System.out.println("Frequency of "+ i + " : " + r);
            r = 0;c = num;
        }
    }
}
