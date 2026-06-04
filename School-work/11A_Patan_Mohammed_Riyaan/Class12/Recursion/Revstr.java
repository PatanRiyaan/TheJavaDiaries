package Recursion;
import java.util.*;
public class Revstr
{
    String str, Rev;
    Revstr()
    {str = Rev = "";}

    void getstr()
    {Scanner sc= new Scanner(System.in); System.out.println("Enter the Word");   str = sc.next();}

    void recReverse(int l)
    {if(l > 0){Rev = Rev + str.charAt(l-1);  recReverse(l-1);}}

    void check(){
        System.out.println("Original String: " + str);
        recReverse(str.length());
        System.out.println("Reverse String: " + Rev);
        System.out.println((Rev.equalsIgnoreCase(str)) ? ("Palindrome String") : ("Not A Palindrome Strting"));
    }

    public static void main(){Revstr ob = new Revstr();ob.getstr();ob.check();}
}
