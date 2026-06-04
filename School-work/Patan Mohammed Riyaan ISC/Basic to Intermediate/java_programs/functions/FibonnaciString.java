package java_programs.functions;
import java.util.*;
/**
 * i) WAP to generate Fibonacci strings: A, B, BA, BAB, BAB BA, BABBA + BAB, (BABBABAB + BAB) + BA,  upto a limit.
 * @author (Patan Mohammed Riyaan)
 * @version (05-11-24)
 * static: no need to call by object creation
 * static variable: 
 * why is main() fucntion always static: By default it becomes "class variable" or "class function" and therefore and can ber accessed by all the methods
 * the .this() function, final: fixed constant
 * therefore, there is also a final method;
 */
public class FibonnaciString
{
    public static void main(String args[])
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the limit");
        int n=sc.nextInt();
        String a="a",b="b";
        System.out.print(a+" "+b+" ");
        String str="";
        for(int i=1;i<=n;i++)
        {
            str=b+a;
            a=b;
            b=str;
            System.out.print(str+" ");
        }

    }
}
