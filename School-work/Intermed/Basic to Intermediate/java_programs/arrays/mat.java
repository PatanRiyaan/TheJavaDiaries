package java_programs.arrays;
import java.util.*;
class mat {
    public static void main(String args[]) {
        Scanner sn = new Scanner(System.in);
        int n = sn.nextInt();
        int arr[][] = new int[n][n];
        int v = 1;
        for(int i = 1; i<=n; i++){
            if(n%2==0&&i%2==0) {
                for(int j = n-1;j>=0;j--) {
                    arr[i-1][j] = v;
                    v++;
                }
            } else {
                for(int j = 0;j<n;j++) {
                    arr[i-1][j] = v;
                    v++;
                }
            }
        }
        for (int i=0;i<n;i++) {
            for (int j=0;j<n;j++) {
                System.out.print(arr[i][j]+"\t");
            }
            System.out.println();
        }
    }
}
