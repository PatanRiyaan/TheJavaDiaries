package java_programs.arrays;
import java.util.*;
import java.io.*;
/**
 * Use Binary Search on a sorted array of characters coming from an input word.
 * e.g: Today is a beautiful day
 * O/P: a beautiful day is Today
 * @author (Patan Mohammed Riyaan)
 * @version (08.08.24)
 */
public class BinarySearch
{
    public static void main(){
        //Binary Search on a sorted array of characters frm an input word
        //USE of: toCharArray() function;
        Scanner sc = new Scanner(System.in);
        char []chr = sc.nextLine().toCharArray();
        char t = ' ';
        System.out.println("The sorted Array is: ");
        System.out.print("| ");
        for(int i = 0; i < chr.length; i++){
            int min = i;
            for(int j = i + 1; j < chr.length; j++){
                if(chr[i] > chr[j]){
                    min = j;
                }
            }
            t = chr[min];
            chr[min] = chr[i];
            chr[i] = t;
            System.out.print(chr[i] + " | ");
        }

        // System.out.println("\nArray after removing duplicate elements: ");
        // //apple chr = p, search the whole thing, if found delete that index
        // //Deletion
        // int ind = 0, n = chr.length;
        // for(int i = 0; i< chr.length; i++){
        // char ele = chr[i];
        // for(int j = i + 1; j < chr.length; j++){
        // if(ele == chr[j]){//Process of deletion =>
        // System.out.println("The element was found: " + chr[j]);
        // ind = j; 
        // for(int k = ind; k < n-1; k++){
        // chr[k] = chr[k+1];
        // }
        // }
        // }
        // }  
        // n--;

        // for(int i = 0; i < n; i++){
        // System.out.print(chr[i] + " | ");
        // }

        System.out.println("\nEnter a character to search from the sorted array: ");
        char ch = sc.next().charAt(0);
        int lb = 0, ub = chr.length-1, p = 0, k = 0;
        while(lb <= ub){
            p = lb + ub;
            p = p/2;

            if(chr[p] < ch)
                ub = ub - 1;
            if(chr[p] > ch)
                lb = lb + 1;
            if(chr[p] == ch){
                k = 1; break;
            }
        }
        if(k == 1){
            System.out.println("The Element is present at: " + p);
        }else
            System.out.println("Element is not present.");
    }
}
