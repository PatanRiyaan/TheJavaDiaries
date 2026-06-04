package java_programs.functions;
import java.util.*;
/**
 * number logic. using constructors and functions
 * Either Default/Parametersied Constructor;
 * 1. Fascinating Number: A fascinating number hold a property, such that when the number is multiplied by 1, 2 and 3
 * and both these products are concatenated with the original  number, all the digits from one to 9 are present exactly once
 * regardless of the number of zeros.
 * e.g: 192, 219, 273,327, 1920, 2019
 * Write a program to display fascinating numbers b/w 2 ranges.e.g., 100 and 3000
 * default constructor, void accept, void calcualte, and void display();
 * @author (Patan Mohammed Riyaan)
 * @version (a version number or a date)
 */
public class FascinatingNumber
{
    static int n, m;
    FascinatingNumber(){
        n = 0; m = 0;
    }

    void accept(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Upper limit n: ");
        n = sc.nextInt();
        System.out.println("Enter the lower limit m: ");
        m = sc.nextInt();
    }

    void calculate(){
        System.out.println("The Fascinating Numbers are: ");
        String s1 = "";
        String s2 = "";
        for(int j = m; j <= n; j++){
            //System.out.println("Index => " + j);
            for(int i = 1; i <= 3; i++)
                s1 += "" + (j * i);
            //System.out.println("S1 of " + j + ": " + s1);
            s2 = isFn(s1);
            //System.out.println("S2 of " + j + ": " + s2);
            if(s2.equals("123456789")){
                display(j);
                s1 = "";
            }
            s1 = "";
            //System.out.println("------------");
        }
    }

    public String isFn(String s1){
        char ch[] = s1.toCharArray();
        String s2 = "";
        for(int i = 0; i < ch.length-1; i++){
            //sort
            int min = i;
            for(int j = i+1; j < ch.length; j++){
                if(ch[min] > ch[j]){
                    min = j;
                }
            }
            char t = ch[min];
            ch[min] = ch[i];
            ch[i] = t;
        }

        for(int i = 0; i < ch.length; i++){
            if(ch[i] != '0')
                s2 += ch[i];
        }
        return s2; 
    }

    public void display(int j){
        System.out.println(j);
    }

    public static void main(){
        FascinatingNumber ob = new FascinatingNumber();
        ob.accept();
        ob.calculate();
    }
}
