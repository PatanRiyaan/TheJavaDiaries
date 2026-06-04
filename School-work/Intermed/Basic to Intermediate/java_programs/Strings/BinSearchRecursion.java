package java_programs.Strings;
import java.util.*;
/**
 * Binary Search to Recursion
 *
 * @author (Patan Mohammed Riyaan)
 * @version (a version number or a date)
 * 
 */
public class BinSearchRecursion
{
    int arr[] = {1, 2, 3, 4, 5, 10, 12, 14, 17, 19};
    private int mid;
    //Base Satement:  if arr[mid] == num => print Successful
    //Recursive Statement: mid = low + high/2, if arr[mid] > num ub = ub - 1, arr[mid] < num lb = lb + 1 again clculate mid
    //returns the position of the number:mid
    
    public int BinRec(int lb, int ub){
        Scanner sc = new Scanner(System.in);
        System.out.println("Ener the number to be searched");
        int num = sc.nextInt();
        //while(lb <= ub)
        if(lb <= ub){
            mid = (lb + ub)/2;
            if(arr[mid] > num){
                ub = ub - 1;
                return BinRec(lb, ub);
            }
            else if(arr[mid] < num){
                lb = lb + 1;
                return BinRec(lb, ub);
            }
            else
                return mid;
        }
        return 0;
    }
}
