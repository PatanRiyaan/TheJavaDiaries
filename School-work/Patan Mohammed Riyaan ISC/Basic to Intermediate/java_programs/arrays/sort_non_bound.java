package arrays;
import java.util.*;
/**
 * Write a description of class sprt_non_bound here.
 * To sort the non-boundary elements:
 *
 * @author (Patan Mohammed Riyaan)
 * @version (27.08.24)
 */
public class sort_non_bound
{

    public static void main(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows: ");
        int r = sc.nextInt();
        int a[][] = new int[r][r];
        int ar[] = new int[(r-2)*(r-2)];
        //leaving 1st row and last row srt all.
        for(int i = 0; i < r; i++){
            System.out.println("Enter elements in " + i +" row:");
            for(int j = 0; j < r; j++){
                a[i][j] = sc.nextInt();
            }
        }
        
        int t = 0;
        for(int i = 1; i < r-1; i++){
            for(int j = 1; j < r-1; j++)
                ar[t++] = a[i][j];            
        }
        t = 0;
        for(int i = 0; i < ar.length; i++){
            int min = i;
            for(int j = (i + 1); j < ar.length; j++){
                if(ar[min] > ar[j]){
                    min = j;
                }
            }
            t = ar[min];
            ar[min] = ar[i];
            ar[i] = t;
        }

        t = 0;
        for(int i = 1; i < r-1; i++){
            for(int j = 1; j < r-1; j++)
                a[i][j] = ar[t++];
        }

        System.out.println("The Matrix is: ");
        for(int i = 0; i < r; i++){
            for(int j = 0; j < r; j++){
                System.out.print(a[i][j] + "\t");
            }
            System.out.println();
        }
    }
}
