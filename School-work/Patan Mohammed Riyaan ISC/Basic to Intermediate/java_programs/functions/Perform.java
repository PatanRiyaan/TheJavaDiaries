package java_programs.functions;
import java.util.*;
/**
 *  define a class to overload the method to display larges element of 
 * an array
 * 
 * void perform(int x[]) -> to display the largest element
 * 
 * void perform(String s,char ch)
 * if ch is F print the first 5 characters
 * if ch is L print last 5 characters'
 * eg s="CARPENTER" ch=F
 * output="CARPE" ch=:L
 * output=ENTER
 *    
 * 
 * void perform(int n) : to print the product of the first and last digits
 * of the number 
 * eg: n=45326
 * output = 4x6 = 24
 * @author (Patan Mohammed Riyaan)
 * @version (18-10-24)
 */
public class Perform
{
    String rev(String s){
        String s1 = "";
        for(int i = s.length()-1; i >= 0; i--){
            s1 = s1 + s.charAt(i);
        }
        return s1;
    }
    
    void perform(int x[]){
        int max = 0;
        for(int i = 0; i < x.length; i++){
            max = Math.max(max, x[i]);
        }
        System.out.println("Largest: " + max);
    }

    void perform(String s, char ch){
        String s1 = rev(s);
        System.out.println((ch == 'F') ? s.substring(0, 5) : (ch == 'L') ? rev(s1.substring(0, 5)) : "Invalid Input");
    }
    
    void perform(int n){
        String nx = Integer.toString(n);
        System.out.println("The number is: " + nx);
        int product = (Integer.valueOf(nx.substring(0,1)) * Integer.valueOf(nx.substring(nx.length()-1)));
        System.out.println("Product is: " + product);
    }
    
    public static void main(){
        Perform ob = new Perform();
    }
}
