package java_programs.functions;
import java.util.*;
/**
 * Design a class VowelWordvto accept a sentence and calculate the frequency of words that begin with a vowel. The words in the input string are seperated by a single blank space and terminated by a fullstop.
 * Class name: VowelWord
 * Data memebrs/ instance variables: 
 * str: to store a sentence
 * freq: store the frequency of the words beginning with a vowel
 * Member Functions:
 * VowelWord(): constructor to initalise data members to legal initial value;
 * void readstr(): to accpet a sentence
 * void freq_vowel(): counts the frequency of the words that begin with a vowel
 * void display(): to diplay the original string and the frequency of the words that begin with a vowel.
 * 
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class VowelWord
{
    String str; int freq, len;
    VowelWord(){
        str = "";
        freq = 0;
        len = 0;
    }

    void readstr(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a sentence(with a single blank and terminate with a fullstop): ");
        str = sc.nextLine().trim();
        len = str.length();
        if(str.charAt(len-1) == '.')
            str = str;
        else
            str = str+".";
        len = str.length();
    }

    void freq_vowel(){
        int i = 0, j =0;
        String s = "";
        int counter = 0;
        //to remove extra spaces!
        for(i = 0; i < len;){
            char x = str.charAt(i);
            if(!Character.isWhitespace(x)){
                s = s+x;
                counter = 0;
            }else{
                s = s+" ";
                for(j = i+1; j < len; j++){
                    if(Character.isWhitespace(str.charAt(j))){
                        counter++;
                    }
                    else{
                        break;
                    }
                }
            }
            i = i + counter;
            i++;
        }
        System.out.println("s: " + s);
        if(s.endsWith(" .")){
            s = s.substring(0, s.length()-2) + ".";
        }

        //Now going on with our job!
        str = s + " ";
        len = str.length();
        s = ""; j = 0;
        int k = 0;
        for(i = 0; i < len; i++){
            char x = str.charAt(i);
            if(x == ' '){
                s = str.substring(j, i).toLowerCase();
                j = i+1;
                if(s.startsWith("a") || s.startsWith("e") || s.startsWith("i") || s.startsWith("o") || s.startsWith("u")){
                    freq = freq + 1;
                }
            }
        }
    }
    void display(){
        System.out.println("The Original String is: " + (str.trim()));
        System.out.println("The frequency of the words that start with a vowel: " + freq);
    }
    public static void main(){
        VowelWord ob = new VowelWord();
        ob.readstr();
        ob.freq_vowel();
        ob.display();
    }
}
