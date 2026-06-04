package java_programs.functions;
import java.util.*;
/**
 * A class ConsChange
 * Class Name: ConsChange
 * Data memebrs/Instance variables:
 * word: stores the word
 * len: stores the length of the word
 * Member functions/methods: 
 * ConsChange(): default constructor
 * void readword(): accpt the word is lowercase
 * void shiftcons(): shifyts all consonants of the word at the beginning followed by vowels: e.g, spoon becomes spnoo
 * void changeword(): changes the case of all occuring consonants of the shifted word to uppercase: e.g., spnoo -> SPNoo
 * void show(): displays the original, shifted and the changed word;
 * Specify the class ConsChange giving the details of the constructor(), void readword(), void shiftcons(), void changeword(), void show().
 * Define the main() function to create an object and call the functions accordingly to enable the task.
 * [ISC - PYQ]
 * @author (Patan Mohammed Riyaan)
 * @version (11-05-24)
String args[]
 */
public class ConsChange
{
    String wrd, swrd, cwrd;
    int len;
    ConsChange(){
        wrd = ""; swrd = ""; cwrd = "";
        len = 0;
    }

    void readword(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the word in lower case: ");
        wrd = sc.next().toLowerCase();
        len = wrd.length();
    }

    void shiftcons(){
        String s = "", s1 = "";
        for(int i = 0; i < len; i++){
            char x = wrd.charAt(i);
            if(x == 'a' || x == 'e' || x == 'i' || x == 'o' ||x == 'u'){
                s += x;//stores all the vowels
            }else
                s1 += x;//stores all the consonants
        }
        cwrd = s1;
        swrd = s;
    }
    void changeword(){
        cwrd = cwrd.toUpperCase();
        swrd = swrd.toLowerCase();
    }
    
    void show(){
        System.out.println("The original word: " + wrd);
        System.out.println("The Shifted word: " + (cwrd.toLowerCase() +swrd));
        System.out.println("The Changed word: " + (cwrd + swrd));
    }

    public static void main(){
        ConsChange ob = new ConsChange();
        ob.readword();
        ob.shiftcons();
        ob.changeword();
        ob.show();
    }
}
