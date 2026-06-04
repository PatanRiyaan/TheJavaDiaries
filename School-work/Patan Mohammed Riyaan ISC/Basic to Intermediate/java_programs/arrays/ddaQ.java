package java_programs.arrays;
import java.util.*;
/**
 * Write a description of class ddaQ here.
 * Write a java program to accept three characters and display the square matrix 
 * e.g:- 1 - *, 2 - ? , 3 = #
 * format: 
 * # * * #
 * ? # # ?
 * ? # # ?
 * # * * #
 * 
 * Daigonals: third characater; 
 * 1st Char in the upper and lower intersection of diagonals
 * 2nd char in the left and right intersection of the diagonals *
 * @author (Patan Mohammed Riyaan)
 * @version (26-08024)
 */
public class ddaQ
{
    public static void main(){
        Scanner sc = new Scanner(System.in);    

        System.out.println("Enter the length of the row: ");
        int r = sc.nextInt();
        int k = r - 1, j =0;
        char a[][] = new char[r][r];

        System.out.println("Enter three characters: ");
        System.out.print("Enter First character: ");
        char c = sc.next().charAt(0);
        System.out.print("Enter Second character: ");
        char c1 = sc.next().charAt(0);
        System.out.print("Enter Third character: ");
        char c2 = sc.next().charAt(0);
        for(int i = 0; i < r; i++){
            for(j = 0; j < r; j++){   
                if(j > i){
                    a[i][j] = c;
                }
                if(j < i){
                    a[i][j] = c1;
                }

                if(i + j > r - 1){
                    a[i][j] = c1;
                }
                if(i > j  &&  i + j > r - 1){
                    a[i][j] = c;
                }
            }
            a[i][i] = c2;
            a[i][r-i-1] = c2;
        }  

        System.out.println("The Matrix is: ");
        for(int i = 0; i < r; i++){
            for(j =0; j < r; j++){
                System.out.print(a[i][j] + "\t");
            }
            System.out.println();
        }
    }
}
