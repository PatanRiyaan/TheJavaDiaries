package java_programs.arrays;
import java.util.*;
/**
 * Write a description of class ninety_deg_shift here.
 *
 * @author (Patan Mohammed Riyaan)
 * @version (10.09.24)
 */
public class ninety_deg_shift
{
    public static void main(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows: ");
        int r = sc.nextInt();
        System.out.println("Enter the number of columns: ");
        int c = sc.nextInt();
        int i = 0, j = 0, k = r-1, z = c-1;
        int a[][] = new int[r][c];//3, c = 4
        int co[][] = new int[c][r];       
        System.out.println("Enter the elemnts in the array: ");
        for(i = 0, k = r-1; i < r; i++, k--){
            System.out.println("Enter in the " + (i+1) + " array: ");
            for(j = 0; j < c; j++){
                a[i][j] = sc.nextInt();
                co[j][k] = a[i][j];//imp line
            }
        }
        
        System.out.println("The Original array: ");
        for(i = 0; i < r; i++){
            for(j = 0; j < c; j++){
                System.out.print(a[i][j] + "\t");
            }
            System.out.println();
        }
        System.out.println("The shfited array: ");
        for(i = 0; i < c; i++){
            for(j = 0; j < r; j++){
                System.out.print(co[i][j] + "\t");
            }
            System.out.println();
        }
    }
}
