package java_programs.arrays;
import java.util.*;
/**
 * Number of passes in Selectin sort and Binary Sort, Number of comparisons, Convert a string to characer arry and
 * Give the Maximum and Minimum character
 * 
 * @author (Patan Mohammed Riyaan)
 * @version (06.08.24)
 */
public class arr_basic
{
    static Scanner sc = new Scanner(System.in);
    private static int[] bubblesort(int N[]){
        int t = 0, p = 0, c = 0, sw = 0;
        for(int i = 0; i < N.length-1; i++){
            for(int j = 0; j < N.length-i-1; j++){
                if(N[j] > N[j + 1]){
                    t = N[j];
                    N[j] = N[j+1];
                    N[j+1] = t;
                    sw++;
                }
                c++;
            }
            p++;
        }
        System.out.println("The Number of Comparisions: " + c);
        System.out.println("No. of Passes: " + p);
        System.out.println("No. of Swaps: " + sw);

        for(int i = 0; i < N.length; i++)
            System.out.print(N[i] + ((i == (N.length - 1)) ? "." : ", "));

        return N;
    }

    private static int[] selctionsort(int N[]){
        int t = 0, p = 0, c = 0, min = 0, sw = 0;
        for(int i = 0; i < N.length-1; i++){
            min = i;
            for(int j = i+1; j < N.length-1; j++){
                if(N[min] > N[j]){
                    min = j;
                }
                c++;
            }
            t = N[min];
            N[min] = N[i];
            N[i] = t;
            sw++;
            p++;
        }
        System.out.println("The Number of Comparisions: " + c);
        System.out.println("No. of Passes: " + p);
        System.out.println("No. of Swaps: " + sw);

        for(int i = 0; i < N.length; i++)
            System.out.print(N[i] + ((i == (N.length - 1)) ? "." : ", "));

        return N;
    }

    public static void StringMaxMin(){
        System.out.println("Enter a string: ");
        String s = sc.nextLine();
        System.out.println("Taken Input!");
        char ch[] = new char[s.length()];
        char max =' ', min = ' '; 
        for(int i = 0; i < s.length(); i++){
            ch[i] = s.charAt(i);
            System.out.println("Ascii Values: " + (int)ch[i]);
            if(i == 0)
                continue;
            if(ch[i-1] > ch[i]){
                max = (char)Math.max(ch[i-1], ch[i]);
                min = (char)Math.min(ch[i-1], ch[i]);
            }
            for(int j = 0; j < s.length(); j++){
                if(max >  ch[j]){
                    max = max;
                    min = ch[j];
                } else{
                    max = ch[j];
                    min = max;
                }
            }
        }

        System.out.println("The Maximum Character is => " + max);
        System.out.println("The Minimum Character is => " + ( (Character.isWhitespace(min))? (min + " (Space) ") : min ));//( (Character.isWhitespace(min))? (min + " (Space) ") : min )
    }

    public static void main(){
        System.out.println("Enter the length of the array: ");
        int p = sc.nextInt();
        int N[] = new int[p];
        System.out.println("Enter numbers one by one");
        for(int i = 0; i < p; i++)
            N[i] = sc.nextInt();
        System.out.println("Bubble Sort");
        bubblesort(N);
        System.out.println("\nSelection Sort");
        selctionsort(N);
    }

}
