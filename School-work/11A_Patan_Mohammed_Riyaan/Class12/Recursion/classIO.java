package Recursion;
import java.util.*;
/*
 * INPUT: IS IT RAINING? YOU MAY GET WET IF IT IS RAINING
 * OUTPUT: IS IT RAINING? 
 * YOU MAY GET WET IF IT IS RAINING
 * cOMMON wORDS    fREQUENCY
 * IS               2
 * IT               2
 * RAINING          2
 * Accept two sentences. A pragraph can be terminated by ? . !
 * Check for the validty of the accepted paragraph for the number of sentences and for the terminating of characters.
 * Seperate the two sentences from the paragraphgs and find the common words in the sentences with their frequency.
 * Display the both the sentences with their common words and thier frequency.
 */
public class classIO
{
    String str, cstr;
    String sent[], words[];
    int freq[];
    int punc;
    classIO(){
        str = ""; punc = 0;
        sent = new String[2];
    }

    int calcpos(String str2){
        for(int j = 0; j < str2.length(); j++){
            char ch = str2.charAt(j);
            if("!?.".indexOf(ch) != -1)
                return j;
        }
        return 0;
    }

    void input(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter two sentences: ");
        str = sc.nextLine() + " ";int i = 0, k = 0, h = 0;
        cstr = str;
        //boolean isSent = true;
        do{
            k = calcpos(str);
            if(k == 0) { System.out.println("Please terminate with \".!?\" "); System.exit(0);}
            sent[i] = str.substring(h, k+1);
            System.out.println(sent[i++]);
            str = str.substring(k+2, str.length());
            if(i == 2 && str.length() != 0){
                System.out.println("Contains more than two sentences");
                System.exit(0);
            }
            else if(str.length() == 0) break;
        }while(true);
    }

    void freq(){
        String wrd = "";
        int k = 0, h = 0, freq = 0;
        for(int i = 0; i < cstr.length(); i++){
            if(Character.isWhitespace(cstr.charAt(i)))
            {
                if(i > 1 && Character.isLetterOrDigit(i-1))
                {
                    words[k++] = cstr.substring(h, i);
                    h = i + 1;
                }
            }
            
            if(i == (cstr.length()-1)){
                for(int j = 0; j < words.length; j++){
                    
                }
            }
        }
    }
}
