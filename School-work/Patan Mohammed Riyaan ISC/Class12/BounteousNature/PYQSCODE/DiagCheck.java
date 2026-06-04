package BounteousNature.PYQSCODE;
/**

 */
public class DiagCheck
{
    int mat[][], n;
    DiagCheck(int size){
        n = size;
        mat = new int[n][n];
        for(int i = 0; i < n; i++)
            for(int j = 0; j < n; j++)
                mat[i][j] = 0;
    }

    void readArray(){
        java.util.Scanner sc = new java.util.Scanner(System.in);
        System.out.println("Enter the array elements: ");
        for(int i = 0; i < n; i++){
            System.out.println("Row Number: " + (i+1));
            for(int j = 0; j < n; j++)
                mat[i][j] = sc.nextInt();
        }
    }

    int diagSum(){
        if(n == 0) return 0;
        return mat[--n][n] + diagSum();
    } //This logic was developed by mistake, but works! BUT n gets to zero
    //method 2:
    int diagSum1(){
        int sum = 0;
        for(int i = 0; i < n; i++)
            sum+=mat[i][i];
        return sum;
    }
    boolean compare(DiagCheck X){
        return this.diagSum() == X.diagSum();
    }

    void print(){
        System.out.println("Matrix: ");
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                System.out.print(mat[i][j] + "\t");
            }
            System.out.println();
        }
    }

    public static void main(){
        System.out.println("Enter the size of the arrays: ");
        java.util.Scanner sc = new java.util.Scanner(System.in);
        int size = sc.nextInt();
        System.out.println("Enter Matrix A: ");
        DiagCheck ob = new DiagCheck(size);
        ob.readArray();
        System.out.println("Matrix A: ");
        ob.print();
        System.out.println("Enter Matrix B: ");
        DiagCheck X = new DiagCheck(size);
        X.readArray();
        System.out.println("Matrix B: ");
        X.print();
        if(ob.compare(X))
            System.out.println("Diagonal sums are EQUAL");
        else
            System.out.println("Diagonal sums are NOT EQUAL");
        ob.n = X.n = size;
    }
}