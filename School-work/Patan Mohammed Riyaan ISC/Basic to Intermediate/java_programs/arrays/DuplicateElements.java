package java_programs.arrays;
import java.util.*;
/**
 * To remove the duplicate elements in an array and sort the array;
 *
 * @author (Patan Mohammed Riyaan)
 * @version (20.08.24)
 *  1 2 3 4 5 7 6 3 9 10 2
 */
public class DuplicateElements
{
    public static void checkDup(int n[]){
        int p = n.length;
        for(int i = 0; i < n.length; i++){
            int ckv = i;
            for(int j = (i+1); j < n.length; j++){
                if(n[ckv] == n[j]){
                    n[j] = 0;
                }
            }
        }

        for(int i = n.length - 1; i > 0; i--){
            if(n[i] != 0){
                n[i - 1] = n[i];
            }

        }
        print(n, p);
        System.out.println("The Array after");
    }

    public static void print(int n[], int len){
        for(int i = 0; i < len; i++){
            System.out.print(n[i] + " ");
        }
    }

    public static void main(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length of the array: ");
        int p = sc.nextInt();
        System.out.println("Enter the numbers one by one: ");
        int n[] = new int[p];
        for(int i = 0; i < p; i++){
            n[i] = sc.nextInt();
        }
        checkDup(n);
    }
}
