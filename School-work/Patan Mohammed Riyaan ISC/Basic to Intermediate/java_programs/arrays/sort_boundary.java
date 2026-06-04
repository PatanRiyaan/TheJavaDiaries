package java_programs.arrays;
import java.util.*;
/**
 * Write a description of class sort_boundary here.
 * Sort Boundary Elements: 
 * @author (Patan Mohammed Riyaan)
 * @version (30/08/24)
 */
public class sort_boundary
{
    public static void main(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Row number: ");
        int r = sc.nextInt();
        int a[][] = new int[r][r];
        int ar[] = new int [r * r];
        int i = 0, j = 0, k = 0;
        for(i = 0; i < r; i++){
            System.out.println("Enter the numbers in the " + (i+1) + " row: ");
            for(j = 0; j < r; j++){
                a[i][j] = sc.nextInt();
            }
        }

        // for(i = 0; i < r; i++){
        // for(j = 0; j < r; j++){
        // if(i != j){
        // if(i == 0){
        // ar[k++] = a[i][j];//First row
        // ar[k++] = a[j][i];//First Column Elements
        // }
        // if(i == r - 1){
        // ar[k++] = a[i][j];//Last row
        // ar[k++] = a[j][i];//Last column//1st column
        // }
        // } else if(i == 0 && j == 0)
        // ar[k++] = a[0][0];
        // else if(i == r-1 && j == r-1)
        // ar[k++] = a[r-1][r-1];
        // }
        // }

        for(i = 0; i < r; i++){
            ar[k++] = a[0][i];
        }
        for(i = 1; i < r; i++){
            ar[k++] = a[i][r-1];
        }
        for(i = r-2; i >= 0; i--){
            ar[k++] = a[r-1][i];
        }
        for(i = r-2; i >= 1; i--){
            ar[k++] = a[i][0];
        }

        for(i = 0; i < ar.length; i++){
            int min = i;
            for(j = (i + 1); j < ar.length; j++){
                if(ar[min] > ar[j]){
                    min = j;
                }
            }
            int t = ar[min];
            ar[min] = ar[i];
            ar[i] = t;
        }

        for(i = 0; i < r; i++){
            for(j = 0; j < r; j++){
                System.out.print(a[i][j]+ "\t");
            }
            System.out.println();
        }

        for(i = 0; i < ar.length; i++)
            System.out.print(ar[i] + "|\t");
        System.out.println();
    }
}
