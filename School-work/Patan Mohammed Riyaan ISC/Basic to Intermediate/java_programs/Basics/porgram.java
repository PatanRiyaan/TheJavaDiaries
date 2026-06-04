package java_programs.Basics;

import java.util.*;
public class porgram
{
    public static void main(){
        int n = 4267, a = 0, b = 0, c = 0, s = 0;
        do{
            a = n/10;
            b = a * 10;
            c = n - b;
            s = s + c;
            System.out.print("Result: " + s + ", ");
            n = a;
        }while(n > 0);
        //therefore it gives the sum of the digits
    }
}
