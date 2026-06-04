package java_programs.arrays;
import java.util.*;
/**
 * Write a program to accept 20 e=employee names in an array in ascending order and print the array;
 * accept the name to be searched from the user and search the name using binary search.
 * If found display the position of the element, else print the apt message!
 * 
 * Complexity: O(n/2)
 * 
 * @author (Patan Mohammed Riyaan)
 * @version (12.08.24)
 */
public class DDA_Two
{
    public static void main(){
        Scanner sc = new Scanner(System.in);
        String sn[] = new String[5];
        String t = ""; int min = 0;
        for(int i = 0; i < sn.length; i++){
            System.out.println("Enter the name of the employee: ");
            sn[i] = sc.nextLine();
        }
        //Checking if it sorted
        for(int j = 0; j < sn.length; j++){
            for(int k = 0; k < sn.length -1- j; k++){// Xatan Pavier // X - 98, P- 80 
                if(sn[k].compareTo(sn[k+1]) > 0){
                    t = sn[k];
                    sn[k] = sn[k + 1];
                    sn[k + 1] = t;
                }
            }
        }
        //Sorted Array:
        for(int i = 0; i < sn.length; i++)
            System.out.print(sn[i] + ((i == (sn.length - 1)) ? "." : ", "));

        System.out.println("\nEnter the NAME of the EMPLOYEE to find: ");
        String n = sc.nextLine();
        int lb = 0, ub = sn.length-1;
        int p = 0, k = 0;
        while(lb <= ub){
            p = (lb + ub)/2;

            if(sn[p].compareTo(sn[ub]) > 0)
                ub = ub - 1;
            if(sn[p].compareTo(sn[lb]) > 0)
                lb = lb + 1;
            if(sn[p].equals(n)){
                System.out.println("Name was found at index: " + (p + 1));
                k = 1;
                break;
            }
            if(k == 1)
                System.out.println("Search was succesful!");
            else
                System.out.println("The Entered name doesnot exist!");
        }
    }   
}
