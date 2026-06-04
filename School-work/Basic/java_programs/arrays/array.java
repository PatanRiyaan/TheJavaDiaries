package arrays;
import java.util.*;
/**
 * Magic square: use right diagonal such that if it exceed then place th enext number in the above region, in the same column
 *  r = n - 1; c = n/2 place 1 in that index
 * @author (Patan Mohammed Riyaan)
 * @version (22.08.24)
 */
public class array
{
    public static void main(){
        Scanner sc = new Scanner(System.in);
        int n = 0; 
        System.out.print("Enter the order of the matrix: ");
        n = sc.nextInt();
        int r = 0, c = 0, i = 0, j = 0;
        r = n-1; c = n/2;
        //DDA of the order:
        int a[][] = new int[n][n];
        for(i = 0; i < n; i++){
            for(j = 0; j < n; j++)
                a[i][j] = 0;
        }
        System.out.println("\nThe DDA is created succesfully! Now assigning values...");
        System.out.println("Assigning 1 at: (" + r + ", " + c + ").");
        a[r][c] = 1;
        int x = 0;
        for(j = 2; j <= n*n; j++){
            if(a[(r+1)%n][(c+1) % n] == 0){
                r = (r+1)%n;
                c = (c+1)%n;
            } else
                r = ( r + (n - 1) )%n;
            a[r][c] = j;
        }

        System.out.println("The matrix is: ");
        for(i = 0; i < n; i++){
            for(j = 0; j < n; j++)
                System.out.print(a[i][j] + "\t");
            System.out.println();
        }

    }
}
