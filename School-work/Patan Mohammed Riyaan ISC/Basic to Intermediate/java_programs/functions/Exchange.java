package java_programs.functions;
import java.util.*;
/**
 * Class Exchange accepts a sentence, and interchange the first alphabet with the 
 * last alphabet, for each word in the sentence
 * excpet for a single letter word.
 * the words in the sentence are seperated by a single blankspace and terminated by a 
 * fullstop.
 * classname: Exchange
 * data-members: 
 * sent: to store the sentence [String]
 * rev: to store the new sentence
 * size[int]: to store the length of the sentence.
 * member-function:
 * Exchange(): default constructor
 * void readsentence(): to input or read the sentence
 * void 'e'xchange: to exchange the first alphabet wih the last for each word.
 * void display: to display the original & modified sentence.
 * @author (your name)
 * @version (a version number or a date)
 */
public class Exchange
{
    String sent, rev;
    int size;
    Exchange(){
        sent = ""; rev = ""; size = 0;
    }

    void readSentence(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the sentence: ");
        sent = sc.nextLine().trim() + " ";
        size = sent.length();
    }

    void exchange(){
        String s1 = "";
        String wrd = "";
        for(int i = 0; i < size; i++){
            char ch = sent.charAt(i);
            
            if(!Character.isWhitespace(ch) && Character.isLetterOrDigit(ch)){
                s1 += ch;
            }
            else{
                if(s1.length() > 1){
                    rev += s1.charAt(s1.length()-1) + s1.substring(1, s1.length()-1) + s1.charAt(0) + " ";
                }else{
                    if(s1.compareTo(" ") > 0)
                    rev += s1 + " ";
                }
                s1 = "";
            }
        }

    }

    void display(){
        System.out.println("The Original sent is: " + sent);
        System.out.println("The Modified sent is: " + rev + ".");
    }

    public static void main(){
        Exchange ob = new Exchange();
        ob.readSentence();
        ob.exchange();
        ob.display();
    }
}
