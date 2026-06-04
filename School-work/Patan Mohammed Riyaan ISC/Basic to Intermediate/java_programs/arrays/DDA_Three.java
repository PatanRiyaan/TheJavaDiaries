package java_programs.arrays;
import java.util.*;
/**
 *1. Sum of Diagonals Principal, Secondary - Done
 *2. Transpose - Done
 *3. Sum of rows and columns - Done
 *4. Sum of all elements - Done
 *5. Mirror Image - Done
 *6. Upper and lower Principal Digonal - Done
 *Upper symmetry: Upper than Principal Diagonal
 *Lower symmetry: Below than Principal Diagnal
 *7. Cyclic solution row and column wise - Done, Column - TODO
 *8. SDA to DDA, and DDA to SDA Use this for sorting
 *9. Boundary Elemnts - Done
 *10. Non-Boundary Elements - Done
 * @author (Patan Mohammed Riyaan)
 * @version (12.08.24)
 * 12
 * 34
 * 43
 * 21
 */
public class DDA_Three
{

    public static void main(){
        Scanner sc = new Scanner(System.in);
        int [][]a = new int[4][4];
        int [][]copy = new int[4][4];
        System.out.println("Enter the array Elements: ");
        for(int i = 0; i < 4; i++){
            System.out.println("Enter the elements of the " + (i+1) + " row: ");
            for(int j = 0; j < 4; j++){
                a[i][j] = sc.nextInt();
                copy[i][j] = a[i][j];
            }
        }
        System.out.println("--------");
        System.out.println("The Array given is: ");
        for(int i = 0; i < 4; i++){
            for(int j = 0; j < 4; j++)   
                System.out.print(a[i][j] + "\t");
            System.out.println();
        }
        System.out.println("--------");
        System.out.println("1) The TRANSPOSE is:");
        for(int i = 0; i < 4; i++){
            for(int j = 0; j < 4; j++)   
                System.out.print(a[j][i] + "\t");
            System.out.println();
        }
        System.out.println("--------");
        System.out.println("Original Array: ");
        for(int i = 0; i < 4; i++){
            for(int j = 0; j < 4; j++)   
                System.out.print(a[i][j] + "\t");
            System.out.println();
        }
        System.out.println("--------");

        System.out.println("2) Sum of the members present in the row and Column: ");
        int r = 0, c = 0, m = 0;
        for(int i = 0; i < 4; i++){
            for(int j = 0; j < 4; j++){
                r += a[i][j];
            }
            System.out.println("The sum of row " + (i+1) + " : " + (r-m));
            m = r;
        }
        m = 0;
        for(int i = 0; i < 4; i++){
            for(int j = 0; j < 4; j++){
                c += a[j][i];
            }
            System.out.println("The sum of Column " + (i+1) + " : " + (c-m));
            m = c;
        }
        System.out.println("Sum of all the elements in row: " + r);
        System.out.println("Sum of all the elements in columns: " + (c));
        System.out.println("Sum of all the elements: " + (r+c));
        System.out.println("--------");

        System.out.println("The sum of Diagonals is: ");
        int p = 0;
        for(int i = 0; i < 4; i++)
            p += a[i][i];
        System.out.println("Principal Diagonal: " + p);
        int s = 0;
        for(int i = 0, k= 3; i < 4; i++, k--)
            s += a[k][i];
        System.out.println("Secondary Diagonal: " + s);
        System.out.println("Total: " + (p+s));
        System.out.println("--------");

        //Boundary Elements:
        // 1 2 3 4
        // 5 6 7 8 
        // 9 101112
        // 13141516
        //6+7+10+11, boundary will be total sum - 6+7+10+11
        int sb = 0, snb = 0;
        for(int i = 0; i < 4; i++){
            for(int j = 0; j< 4; j++){
                sb += a[i][j];
            }
        }
        for(int i = 1; i <= 2; i++){
            for(int j = 1; j <= 2; j++){
                snb += a[i][j];
            }
        }
        System.out.println("The Sum of Non-Number Elemetns: " + snb);
        System.out.println("The Sum of Boundary Elements: " + (sb - snb));
        System.out.println("--------");

        //Mirror Image:
        //1 2 3 = 3 2 1
        //4 5 6 = 6 5 4
        //7 8 9 = 9 8 7
        int mi[][] = new int[4][4];
        for(int i = 0; i < 4; i++){
            for(int j = 0, k = a.length - 1; j < 4; j++){
                mi[i][j] = a[i][k]; 
                k--;
            }
        }
        System.out.println("The Mirror Image is: ");
        for(int i = 0; i < 4; i++){
            for(int j = 0; j< 4; j++){
                System.out.print(mi[i][j] + "\t");
            }
            System.out.println();
        }
        System.out.println("--------");

        //Upper and Lower Diagonal
        System.out.println("Lower Diagonal: ");
        for(int i = 0; i < 4; i++){
            for(int j = 0; j < 4; j++){
                if(j < i){
                    System.out.print(a[i][j] + "\t");
                }
            }
            System.out.println();
        }
        System.out.println("Upper Diagonal: ");
        for(int i = 0; i < 4; i++){
            for(int j = 0; j < 4; j++){
                if(j > i){
                    System.out.print(copy[i][j] + "\t");
                } else{
                    copy[i][j] = 0;
                    System.out.print(copy[i][j] + "\t");                    
                }  
            }
            System.out.println();
        }        
        System.out.println("--------");
        System.out.println("Original Array: ");
        for(int i = 0; i < 4; i++){
            for(int j = 0; j < 4; j++){ 
                System.out.print(a[i][j] + "\t");
                copy[i][j] = a[i][j];
            }
            System.out.println();
        }
        System.out.println("--------");

        System.out.println("Shifiting the array row wise: ");
        // 1 2 3    4 5 6
        // 4 5 6    7 8 9
        // 7 8 9    1 2 3 
        for(int j = 0; j < 4; j++){
            copy[3][j] = a[0][j];
        }
        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 4; j++){
                copy[i][j] = a[i+1][j];
            }
        }
        for(int i = 0; i < 4; i++){
            for(int j = 0; j < 4; j++){ 
                System.out.print(copy[i][j] + "\t");
            }
            System.out.println();
        }
        System.out.println("--------");
        
        System.out.println("Shifiting the array column wise: ");
        //1 2 3     2 3 1
        //4 5 6     5 6 4
        //7 8 9     8 9 7
        for(int j = 0; j < 4; j++){
            copy[j][3] = a[j][0];
        }
        for(int i = 0; i < 4; i++){
            for(int j = 0; j < 3; j++){
                copy[i][j] = a[i][j + 1];
            }
        }
        for(int i = 0; i < 4; i++){
            for(int j = 0; j < 4; j++){ 
                System.out.print(copy[i][j] + "\t");
            }
            System.out.println();
        }
        System.out.println("--------");
    }
}

