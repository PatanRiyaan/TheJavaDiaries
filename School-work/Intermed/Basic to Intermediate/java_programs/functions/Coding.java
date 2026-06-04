package java_programs.functions;
import java.util.*;
/**
 * Define  a class Coding to perform string related operations on a word containing 
 * alphabets only.
 * Example: "Java"
 * Output: Original word: Java
 * J = 74
 * a = 97
 * v = 118
 * a = 97
 * Lowest ASCII code: 74
 * Highest ASCII code: 118
 * Class name       Coding
 * Data Memmebrs: 
 * wrd: stores the word
 * len: stores the length of the word
 * 
 * Method/Member functions:
 * Coding(): Default constructor to initialise the data members with legal initial values
 * void accept(): to accept a word
 * void find(): to display all te characters of 'wrd' along with their ASCII values.
 * Also displays the lowest ACCI code and the highest ACII code in 'wrd'
 * void show(): to display the original word and all the characters of 'wrd' along with their ASCII code
 * Also displays the lowest ACCI code and the highest ACII code in 'wrd' by invoking the function find()
 * 
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Coding
{
    String wrd; int len;
    Coding(){
        wrd = ""; len = 0;
    }
    void accept(){
        Scanner sc =  new Scanner(System.in);
        System.out.println("Enter the word: ");
        wrd = sc.next();
        len = wrd.length();
    }
    void find(){
        int max = 0, min = wrd.charAt(0);
        for(int i = 0; i < len; i++){
            System.out.println((wrd.charAt(i)) + " = " + (int)(wrd.charAt(i)));
            max = Math.max(max, wrd.charAt(i));
            min = Math.min(min, wrd.charAt(i));
        }
        System.out.println("Lowest ASCII code: " + min);
        System.out.println("Highest ASCII code: " + max);
    }
    void show(){
        System.out.println("Original word: " + wrd);
        find();
    }
    public static void main(){
        Coding ob = new Coding();
        ob.accept();
        ob.show();
    }
}
