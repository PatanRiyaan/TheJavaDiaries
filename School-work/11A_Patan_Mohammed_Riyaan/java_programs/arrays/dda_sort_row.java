package arrays;
import java.util.*;
/**
 * Write a description of class dda_sort_row here.
 *
 * @author (Patan Mohammed Riyaan)
 * @version (13.09.24)
 */
public class dda_sort_row
{
    public static void main(){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the rows and columns of the array: ");
        System.out.print("\tr: ");
        int r = sc.nextInt();
        System.out.print("\tc: ");
        int c = sc.nextInt();

        int a[][] = new int[r][c];

        for(int i = 0; i < r; i++){
            System.out.println("The Elements are: ");
            for(int j = 0; j < c; j++){
                a[i][j] = sc.nextInt();
            }
        }
        int t = 0;
        for(int i = 0; i < r; i++){
            for(int j = 0; j < c-1; j++){
                for(int k = 0; k < r-j-1; k++){
                    if(a[k][j] > a[k+1][j]){
                        t = a[k][j];
                        a[k][j] = a[k+1][j];
                        a[k+1][j] = t;
                    }
                }
            }
        }

        for(int i = 0; i < r; i++){
            for(int j = 0; j < c; j++){  
                System.out.print(a[i][j] + "\t");
            }
            System.out.println();
        }
    }
}
