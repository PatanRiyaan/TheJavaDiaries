package BounteousNature;
import java.util.*;
/**
 * Write a description of class fdkfl here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class fdkfl
{
    public static void main(){
        Scanner sc = new Scanner(System.in);
        int max = 0;//static
        System.out.println("Enter 2 numbers: ");
        int a = sc.nextInt();//dynamic
        int b = sc.nextInt();
        if(a > b)
            max = a;
        else
            max = b;
        System.out.println(max);
        max = (a < b) ? a : b;
        System.out.println(max);
        System.out.println("");
    }
}