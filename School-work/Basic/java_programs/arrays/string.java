package arrays;
import java.util.*;
/**
 * Write a description of class string here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class string
{
    public static void main(){
        Scanner sc =new Scanner(System.in);
        String s[] = new String[10];
        int k = 0, j = 0, i = 0, n = 0;
        System.out.println("Enter a String: ");
        String st = sc.nextLine() + " ";
        for(i = 0; i < st.length(); i++){
            char ch = st.charAt(i);
            if(Character.isWhitespace(ch)){
                s[j] = st.substring(k, i);
                k = i + 1;
                n = Math.max(s[j].length(), n);
                j++;
            }
        }
        
        //we can create a dda such that the ith element will occupy the columns in decreasing order.
        char ar[][] = new char[j][n];
        
        for(i = 0; i < j; i++){
            for(k = 0; k < n; k++){
                ar[i][k] = ' ';
            }
        }

        for(i = 0; i < j; i++){
            for(k = 0; k < s[i].length(); k++){
                ar[i][k] = s[i].charAt(k);
            }
        }
        
        //Print the output;
        for(i = 0; i < n; i++){
            for(k = 0; k < j; k++){
                System.out.print(ar[k][i] + "\t");
            }
            System.out.println();
        }

    }
}
