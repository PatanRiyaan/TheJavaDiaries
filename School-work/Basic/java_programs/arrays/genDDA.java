package arrays;

/**
 * Accept the order where N. order: N * N Autofill elemetns.
 * 
 * Generate matrix of order N where N is odd, this generated dda where where sum of principal, secondary, each row and each column 
 * are all same is called a magic square - No repetation of digits 1 < x < N square where x is the limit
 * below, r1 = 15, r2 = 15, r3 = 15, c1 = 15, c2 = 15,  c3 = 15, pd = 15, sd = 15;
 * Print the matrix in spiral order
 * 492761835
 *   4 9 2
 *   ->->->|
 *   3 5 7 |
 *  ->->   |  
 *  |8 1 6 |
 *  <-<-<-
 *
 * @author (Patan Mohammed Riyaan)
 * @version (20.8.24)
 */
public class genDDA
{
    public static void gen(int N){
        int dda[][] = new int[N][N];
        //using Math.random to fill the elemtents one by one;
        for(int i = 0; i < N; i++){
            for(int j = 0; j < N; j++){
                //(int) ((Math.random() * (n - m)) + m) where m = upper limit, n = lower limit
                int rn = (int) ((Math.random() * (1 - (N * N))) + (N * N));
                dda[i][j] = rn;
            }
        }

        System.out.println("The Generated Array of the order "+ N +" * " + N + " is : ");
        for(int i = 0; i < N; i++){
            for(int j = 0; j < N; j++){
                System.out.print(dda[i][j] + "\t");
            }
            System.out.println();
        }
        spiral(dda, N);
    }

    public static void spiral(int dda[][], int N){
                System.out.println("THE SPIRAL FORM IS: ");
        //stops at (1, 1); order 0,0; 0,1; 0,2;  1,2  2,2  2,1 2,0  1,0  1,1
        int i = 0, j = 0;
        String st = "";
        for(j = 0; j < N; j++){
            st += dda[0][j];
        }
        st += " ";
        for(i = 1; i < N; i++){
            st += dda[i][N-1];
        }
        st += " ";
        
        for(j = (N-1) - 1; j >= 0; j--){
            st += dda[N-1][j];
        }
        st += " ";
        
        for(j = N-1-1; j >= 1; j--){
            st += dda[j][0];
        }
        st += " ";
        
        for(j = 1; j <= 2; j++){
            st += dda[1][j];
        }
        st += " ";
        for(j = 2; j >= 1; j--){
            st += dda[2][j];
        }
        st += "";
        //st += dda[1][1];
        System.out.println(st);
    }

    public static void magicsq(int N){
        int dda[][] = new int[N][N];
        int pd = 0, sd1 = 0, r = 0, c = 0;
        int sum = 0;
        int choice[] = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        do{
            //using Math.random to fill the elemtents one by one;
            for(int i = 0; i < N; i++){
                for(int j = 0; j < N; j++){
                    //(int) ((Math.random() * (n - m)) + m) where m = upper limit, n = lower limit
                    int rn = (int) ((Math.random() * (j - ((N * N) - 1) )) + ((N * N) - i) );
                    dda[i][j] = choice[rn];
                }
            }
            
            // Check for duplicate elements:

            //Calculating nessecary items:
            for(int i = 0; i < N; i++){
                for(int j = 0; j < N; j++){
                    r += dda[i][j];
                }
            }
            for(int i = 0; i < N; i++){
                for(int j = 0; j < N; j++){
                    c += dda[j][i];
                }
            }
            for(int i = 0; i < N; i++){
                pd += dda[i][i];
            }
            sd1 = 0;
            for(int i = 0; i < N; i++){
                int k = 2;
                sd1 = dda[k][i] + sd1;
                k--;
            }
            System.out.println("Principal Diagonal: " + pd);
            System.out.println("Secondary Diagonal: " + sd1);
            System.out.println("Row: " + r);
            System.out.println("Columns: " + c);
            for(int i = 0; i < N; i++){
                for(int j = 0; j < N; j++){
                    System.out.print(dda[i][j] + "\t");
                }
                System.out.println();
            } 

            sum = pd+sd1+r+c;
            System.out.println("Sum: " + sum + " " + (sum/4));
            sum = sum/4;
            if(sum == pd && sum == sd1 && sum == r && sum == c){
                for(int i = 0; i < N; i++){
                    for(int j = 0; j < N; j++){
                        System.out.print(dda[i][j] + "\t");
                    }
                    System.out.println();
                } 
                
            }
            break;
        } while(r != (sum/4));
    }
}
