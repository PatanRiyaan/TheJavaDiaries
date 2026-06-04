package java_programs.functions;
import java.util.*;
/**
 * In b/w space
 * An odious is a whole number: not a binary: which has odd number of 1's in it's binary equivalent
 * So u must have a n-1 index of whole numbers, which must be converted to binary and check if odd number of ones.
 * 
 * classname: Odious
 * data-members: 
 * int num[]: to store elements of maximum size 150
 * int n: is the actual size of the array.
 * 
 * member-functions:
 * Odious(): Default construction to store '0' in each array location
 * Odious(int nx): Parameterised constructor to assign the argument nx to n as the size of the array
 * void inputArray(): to Enter n elements in to the array num.
 * void printOdious(): to read the numbers one by one from the array and print only the Odious numbers
 * @author (your name)
 * @version (a version number or a date)
 */
public class Odious
{
    int num[], n;
    static Scanner sc = new Scanner(System.in);
    Odious(){
        num = new int[150];//automatically assigns 0
        n = 0;
    }

    private static String rev(int n){
        String s = Integer.toString(n);
        String rev = "";
        for(int i = s.length()-1; i >= 0; i--){
            rev += s.charAt(i);        
        }
        return rev;
    }

    Odious(int nx){
        n = nx;//length of the array.
        num = new int[n];
    }

    void inputArray(){
        System.out.println("The array size is: " + n);
        for(int i = 0; i < n; i++){
            System.out.print("Enter whole number in index- " + (i+1) + ": ");
            num[i] = sc.nextInt();
        }
        System.out.println();
    }

    void printOdious(){
        int ones = 0;
        int dummy = 0;
        for(int i = 0; i < n; i++){
            dummy = num[i];
            int rem = 0;
            while(dummy > 0){
                rem = rem * 10 + (dummy % 2);
                ones = ((dummy % 2) == 1) ? (ones + 1): ones;
                dummy /= 2;
            }
            String bin = rev(rem);
            if(ones % 2 != 0){
                System.out.print(num[i] + ", ");
            }
            ones = 0;
        }
        System.out.println();
    }

    public static void main(){
        int nx = 0;
        Odious ob = new Odious();
        System.out.println("Enter the length of the Array: ");
        nx = sc.nextInt();
        Odious ob1 = new Odious(nx);
        ob1.inputArray();
        ob1.printOdious();
    }
}
