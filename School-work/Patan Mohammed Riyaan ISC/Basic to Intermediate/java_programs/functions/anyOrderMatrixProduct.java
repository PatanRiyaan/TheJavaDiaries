package java_programs.functions;
import java.util.*;
/**
 *
 * @author (Patan Mohammed Riyaan)
 * @version (14-10-24)
 */
public class anyOrderMatrixProduct
{
    int r, r1, c, c1;
    public anyOrderMatrixProduct(int x, int y,  int z, int a){
        r = x;
        r1 = y;
        c = z;
        c1 = a;
    }
    static Scanner sc = new Scanner(System.in);
    public static int[][] accept(int r, int c){
        int x[][] = new int[r][c];
        for(int i = 0; i < r; i ++){
            System.out.println("Enter the elements in row " + (i+1) + " : ");
            for(int j = 0; j < c; j++){
                x[i][j] = sc.nextInt();
            }
        }
        return x;
    }
    
    public static void print(int x[][], int r, int c){
        for(int i = 0; i < r; i++){
            for(int j = 0; j < c; j++){
                System.out.print(x[i][j] + "\t");
            }
            System.out.println();
        }
    }
    
    public static void product(int a[][], int b[][]){
        int pr = a.length, pc = b[0].length;
        int p[][] = new int[pr][pc];
        for(int i = 0; i < pr; i++){
            for(int j = 0; j < pc; j++){
                p[i][j] = 0;
                for(int k = 0; k < b.length; k++){
                    p[i][j] += a[i][k] * b[k][j];
                }
            }
        }
        System.out.println("xxxxxxxxxxxxx\nProduct of Order: (" + pr + " x " + pc +") ");
        print(p, pr, pc);
        System.out.println("xxxxxxxxxxxxx");
    }
    
    public static void main(){
        System.out.println("Enter the number of rows of matrix A: ");
        int r = sc.nextInt();
        System.out.println("Enter the number of columns of matrix A: ");
        int c = sc.nextInt();
        int a[][] = accept(r, c);
        System.out.println("Enter the number of rows of matrix B: ");
        int r1 = sc.nextInt();
        System.out.println("Enter the number of columns of matrix B: ");
        int c1 = sc.nextInt();
        int b[][] = accept(r1, c1);
        
        System.out.println("xxxxxxxxxxxxx\nMatrix A of Order: (" + r + " x " + c +") ");
        print(a, r, c);
        System.out.println("xxxxxxxxxxxxx");
        System.out.println("xxxxxxxxxxxxx\nMatrix B of Order: (" + r1 + " x " + c1 +") ");
        print(b, r1, c1);
        product(a, b);
        anyOrderMatrixProduct ob = new anyOrderMatrixProduct(r, r1, c, c1);
    }
}
