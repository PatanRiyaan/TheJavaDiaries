package java_programs.arrays;
import java.util.*;
class Transpose{
    public static void main(){
        Scanner sc = new Scanner(System.in);
        
        int a[][] = {
            {1, 2, 3, 5, 11},
            {4, 5, 6, 10, 22},
            {7, 8 , 9, 12, 24},
            {10, 23, 45, 67, 89}
        };
        for(int j = 0; j < 5; j++){
            for(int i = 0; i < 4; i++){
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }
    }
}
