package BounteousNature.PYQSCODE;
import java.util.*;
/**

 */
public class Sorting
{
    static Scanner sc = new Scanner(System.in);
    String txt; int leng;
    Sorting(){
        txt = "";
        leng = 0;
    }
    void readtxt(){
        System.out.println("Enter the word in lower case: ");
        txt = sc.next().toLowerCase();
        leng = txt.length();
    }
    void sorttxt(){
        char ch[] = new char[leng];
        char temp;
        //new: char ch[] = txt.toCharArray();
        for(int i = 0; i < leng; i++)
            ch[i] = txt.charAt(i);
        for(int i = 0; i < leng - 1; i++){
            for(int j = 0; j < leng -i -1; j++){
                if(ch[j] > ch[j+1]){
                     temp = ch[j];
                     ch[j] = ch[j + 1];
                     ch[j + 1] = temp;
                }
            }
        }
        //System.out.println("The String is: " + new String(ch));
        System.out.println("The String is: ");
        for(int i = 0; i < leng; i++)
            System.out.print(ch[i]);
        System.out.println();
    }
    void changedtxt(){
        String changed = "";
        for(int i = 0; i < leng; i++){
            char ch = txt.charAt(i);
            if("aeiou".indexOf(ch) != -1)
                changed += Character.toUpperCase(ch);
            else
                changed += ch;
        }
        txt = changed;
    }
    void out(){
        System.out.println("Changed word is: " + txt);
    }
    public static void main(){
        Sorting ob = new Sorting();
        ob.readtxt();
        ob.sorttxt();
        ob.changedtxt();
        ob.out();
    }
}