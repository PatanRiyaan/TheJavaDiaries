package functions;
import java.util.*;
/**
 * Th potenetial of a word is fpund by adding the ASCII values of the alphabets. A - 65, Z -90
 * Example: BALL
 * Potential = 66+65+76+76 = 283
 * WAP tp accept a sentenvce which MAY BE erminated by either ".", "?" or "!"
 * The word of sentece is seperated by a blank space and are in UPPERCASE.
 * Decosde the words according to their potential and atrange them in ascending order of their potential strength
 *
 * @author (Patan Mohammed Riyaan)
 * @version (a version number or a date)
 */
public class ASCII
{
    int p[] = new int[1000], len;
    String str;
    String s[] = new String[1000];
    ASCII(){
        for(int i = 0; i < 1000; i++){
            p[i] = 0;
            s[i] = "";
        }
        str= "";
    }

    void accept(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string: ");
        str = sc.nextLine().toUpperCase();
        boolean x = (str.charAt(str.length()-1) == '.' || str.charAt(str.length()-1) == '!' || str.charAt(str.length()-1) == '?');
        if(x == false){
            System.out.println("INVALID INPUT");
            System.exit(0);
        }
        len = (x) ? (str.length()-1) : str.length();
        if(x){
            str = str.substring(0, len) + " ";
            System.out.println(str);
        } else {
            str = str + " ";
        }
        len = str.length();
    }

    void calculatePotential(){
        int counter = 0;
        String s1 = ""; 
        int j = 0, x = 0;
        for(int i = 0; i < len; i++){
            char ch = str.charAt(i);
            System.out.println("-> "+ ch);
            if(ch == ' '){
                s1 = str.substring(j, i);
                s[x] = s1;
                j = i + 1;
                p[x] = potent(s1);
                System.out.println("Word is:*" + s1 + "*, potential is: " + p[x]);
                x++;
            }
        }
        len = x;
    }

    int potent(String s){
        int p = 0;
        for(int i = 0; i < s.length(); i++){
            p += (int)s.charAt(i);
        }
        return p;
    }

    void arrange(){
        String t = "";
        int temp = 0;
        for(int i = 0; i <len-1; i++){
            int min = i; 
            for(int j = i+1; j < len; j++){
                if(p[min] > p[j]){
                    min = j;
                }
            }
            t = s[min];
            temp = p[min];
            s[min] = s[i];
            p[min] = p[i];
            s[i] = t;
            p[i] = temp;
        }
        display();
    }

    void display(){
        for(int i = 0; i < len; i++){
            System.out.print(s[i] + " ");
        }
        System.out.println();
    }

    public static void main(){
        ASCII ob = new ASCII();
        ob.accept();
        ob.calculatePotential();
        ob.arrange();
    }
}
