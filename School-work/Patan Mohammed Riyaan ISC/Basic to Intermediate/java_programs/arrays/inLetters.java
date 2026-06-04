package arrays;
import java.util.*;
/**
 * Write a description of class inLetters here.
 *
 * @author (Patan Mohammed Riyaan)
 * @version (13.09.24)
 */
public class inLetters
{
    public static void main(){
        Scanner sc = new Scanner(System.in);
        //first for 4 digits:
        //1 2 3 4
        // a[0] = 4, a[1] = 3, a[2] = 2, a[3] = 1
        // no prefix, thirty, hundred, thousand
        String words[] = {"One", "Two", "Three", "Four", "Five", "Six", "Seven", "Eight", "Nine", "Ten",
                "Eleven", "Twelve", "Thirteen", "Forteen", "Fifteen", "Sixteen", "Seventeen", "Eighteen", "Nineteen", "Twenty",
                "Thirty", "Forty", "Fifty", "Sixty", "Seventy", "Eighty", "Ninety", "Hundred", "Thousand", "Lakh(s)"};
        System.out.println("Enter a Number: ");
        int n = sc.nextInt();
        int no = n;
        int i = 0;
        while(no != 0){
            i++;
            no /= 10;
        }
        no = n;
        int a[] = new int[i];

        if(i == 1)//single digit number
            System.out.println(words[no]);
        else if(no <= 20)
            System.out.println(words[no]);
        else if(i <= 3 && i > 1 && no >= 20){//Double Digit or Three digit number           
            while(no != 0){// 22. a[1] = 2, a[0] = 2
                // 30, a[1] = 0, a[0]= 3
                a[--i] = no % 10;// getting the digits
                no /= 10;
            }
            //System.out.println( (a[0] != 0) ? words[a[0] - 1] );
        }
    }
}
