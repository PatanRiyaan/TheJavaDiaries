package java_programs.functions;
import java.util.*;
/**
 * Write a description of class MatrixProduct here.
 *
 * @author (Patan Mohammed Riyaan)
 * @version (13-10-24)
 */
public class MatrixProduct
{
    public static void product(int a[][], int b[][]){
        int p[][] = new int[4][4];
        for(int i = 0; i < 4; i++){
            for(int j = 0; j < 4; j++){
                p[i][j] = 0;
                for(int k = 0; k < 4; k++)//important
                    p[i][j] +=  a[i][k] * b[k][j];// important
            }
        }
        print(a, b, p);
    }
    public static void print(int a[][], int b[][], int p[][]){
        System.out.println("The Matrix 01 is: ");
        for(int i = 0; i < 4; i++){
            for(int j = 0; j < 4; j++){
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("The Matrix 02 is: ");
        for(int i = 0; i < 4; i++){
            for(int j = 0; j < 4; j++){
                System.out.print(b[i][j] + " ");
            }
            System.out.println();
        }
        System.out.println("The Product Matrix is: ");
        for(int i = 0; i < 4; i++){
            for(int j = 0; j < 4; j++){
                System.out.print(p[i][j] + " ");
            }
            System.out.println();
        }
    }
    public static void main(){
        int a[][] = new int[4][4];
        int b[][] = new int[4][4];
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the elements in Matrix 01: ");
        for(int i = 0; i < 4; i++){
            for(int j = 0; j < 4; j++){
                a[i][j] = sc.nextInt();
            }
        }
        System.out.println("Enter the elements in Matrix 02: ");
        for(int i = 0; i < 4; i++){
            for(int j = 0; j < 4; j++){
                b[i][j] = sc.nextInt();
            }
        }
        product(a, b);
    }
}
