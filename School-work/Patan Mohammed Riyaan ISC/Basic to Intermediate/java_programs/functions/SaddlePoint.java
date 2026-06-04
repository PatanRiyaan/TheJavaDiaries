package java_programs.functions;
import java.util.*;
/**
 * Saddle point is an element's coordinates in a 2D array, in which the highest element in the respected row is the lowest element in the column
 * max in column min in row
 * e.g.,  -     -
 *       |[3] 4 8 0|
 *       |1 x x x|
 *       |2 x x x|
 *        -     - 
 * [3] - is the saddle point
 * e.g. 2,
 * 10 12 07 03 12
 * 03 [10] 06 02 08
 * 18 24 17 06 10
 * 15 21 10 [08] 12
 * 01 18 22 04 15
 * @author (Patan Mohammed Riyaan)
 * @version (12-11-24)
 */
public class SaddlePoint
{
    int a[][];
    int r, c;
    SaddlePoint(){
        a = new int[100][100];
        r = 0; c = 0;
        for(int i = 0; i < 100; i++){
            for(int j = 0; j < 100; j++)
                a[i][j] = 0;
        }
    }

    void readlist(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows: ");
        r = sc.nextInt();
        System.out.println("Enter the number of column: ");
        c = sc.nextInt();
        a = new int[r][c];
        System.out.println("-------");
        System.out.println("Enter the array elements one by one: ");
        for(int i = 0; i < r; i++){
            System.out.println("Enter the array elements in row number: " + (i+1));
            for(int j = 0; j < c; j++){
                a[i][j] = sc.nextInt();
            }
        }
    }

    void searchSaddle(){
        int maxRow = 0, max = 0, maxCol = 0, min = a[0][0];
        for(int i = 0; i < r; i++){
            for(int j = 0; j < c; j++){
                //find maximum element in the row:
                max = Math.max(max, a[i][j]);
                if(max == a[i][j]){
                    maxRow = i;//position of the maximum number in the row;
                    maxCol = j;//position of the maximum number in the row;
                }
                System.out.println("The Position of the maximum number in row: " + "("+ (maxRow+1) + "," + (maxCol+1)+")" + ", " + max);
                //Now checking the column:
                for(int k = 0; k < c; k++){
                    min = Math.min(min, a[k][maxRow]);
                }
                System.out.println("Minimum element is: " + min);
                if(max == min){
                    System.out.println("The saddle point is: " + max);
                }
            }
            max = 0; min = a[0][0];
        }
    }
    
    void searchSaddle2(){
        //max in column min in row
    }
    
    public static void main(){
        SaddlePoint ob = new SaddlePoint();
        ob.readlist();
        //ob.searchSaddle();
        ob.searchSaddle2();
    }
}
