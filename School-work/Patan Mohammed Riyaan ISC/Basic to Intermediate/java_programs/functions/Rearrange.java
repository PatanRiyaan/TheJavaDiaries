package java_programs.functions;
import java.util.*;
/**
 * Accept a word in Uppercase and check for the position for the first occurence of a vowel
 * and preform the following operations:
 * (i) Wordsd which begin with a vowel are concatinated with "Y"
 * e.g, EUROPE, EUROPEY
 * (ii)Words that contain a vowel in between should have the first part from the positon of the vowels
 * till the end, followed by the part of the string from beginning till position of the vowel and is
 * concatinated with "C". ForexAMPLE: PROJECT => OJECTPRC
 * (iii) word that DO NOT contain a vowel are concatinated with N. e.g., SKY => SKYN
 * 
 * Define a class Rearrange using the descritpions of the data memebers and memeber functions
 * Class Name: Rearrange
 * Data Members/Instance Variables:
 * Txt: string to store a word.
 * Cxt: string to store the rearranged word
 * len: Integer to store length of the word.
 * Memeber Functions/ Methods:
 * Rearrange(): A default constructor to initialise the instance varibales
 * void readword(): to accept the word in Txt in Upper Case
 * void convert(): converts the word into its changed form accd, to the rules i, ii, iii
 * and stores it in string Cxt.
 * void display(): to print original and the changed word.'
 * 
 * Specify the class Rearrange() giving the details of the constructor, functions void readword(), void
 * convert(), and void display(). Write a main() function to create an object and call the functions
 * [ISC: 2010]
 *
 * @author (Patan Mohammed Riyaan)
 * @version (04-11-24)
 */
public class Rearrange
{
    static Scanner sc = new Scanner(System.in);
    String Txt, Cxt;
    int len;
    Rearrange(){
        Txt = "";Cxt="";len=0;        
    }

    void readword(){
        System.out.println("Enter the word: ");
        Txt = sc.next().toUpperCase();
        len = Txt.length();
    }

    void convert(){
        boolean isStartVowel = ( Txt.startsWith("A") || Txt.startsWith("E") || Txt.startsWith("I") ||
                Txt.startsWith("O") || Txt.startsWith("U")),
        isEndVowel = ( Txt.endsWith("A") || Txt.endsWith("E") || Txt.endsWith("I") ||
                Txt.endsWith("O") || Txt.endsWith("U"));
        int counter = 0;
        for(int i = 1; i < len; i++){
            char ch = Txt.charAt(i);
            if(ch == 'A' || ch == 'E' || ch == 'O' || ch == 'I' || ch == 'U'){
                counter++;                    
            }
        }
        //(!isStartVowel && !isEndVowel && !isMiddleVowel)

        if(isStartVowel){
            Cxt = Txt + "Y";
        } else if(!isStartVowel && !isEndVowel && counter > 0){
            br: for(int i = 1; i < len; i++){
                char ch = Txt.charAt(i);
                if(ch == 'A' || ch == 'E' || ch == 'O' || ch == 'I' || ch == 'U'){
                    Cxt = Txt.substring(i) + Txt.substring(0, i) + "C";
                    break br;
                }
            }
        }else{
            Cxt = Txt + "N";
        }
    }

    
    public void display()
    {
        System.out.println("The Original Word is: " + Txt);
        System.out.println("The Rearranged Word is: " + Cxt);
    }


    public static void main(){
        Rearrange ob = new Rearrange();
        ob.readword();
        ob.convert();
        ob.display();
    }
}
