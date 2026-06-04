package BounteousNature.PYQSCODE;
import java.util.*;
/**

 */
public class outputQ
{
    void cal(int n){
        if(n > 1){
            System.out.println(n + " ");
            if(n % 2 != 0){
                n = 3 * n + 1;
                System.out.println(n + " ");
            }
            cal(n/2);
        }
    }
    
    int think(int arr[], int f, int l){
        if(f > l) return 0;
        else{
            int current = (arr[f] % 2 == 0) ? arr[f] : 0;
            return current + think(arr, f+1, l);
        }
    }
    
    String getPart(String str, int b, int h){
        int beg = b;//?1? = b
        int end = b + h - 1;
        String g = "";
        while(beg <= end && beg >= 0 && end < str.length()){
            g += str.charAt(beg);//?2? = h is wrong as h is just the number of characters. 
            beg++;//?3? beg++
        }
        return g;
    }
}