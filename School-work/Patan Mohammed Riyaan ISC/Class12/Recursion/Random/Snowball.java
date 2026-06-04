package Recursion.Random;
import java.util.Scanner;

class Snowball{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String s = in.nextLine();

        char last = s.charAt(s.length() - 1);
        if(last != '.' && last != '?'){
            System.out.println("INCORRECT TERMINATING CHARACTER. INVALID INPUT");
            return;
        }

        int len = 0;
        String word = "";
        boolean status = true;

        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);

            if(Character.isLetterOrDigit(ch)){
                word += ch;
            }
            else{
                if(word.length() > 0){
                    if(len == 0)
                        len = word.length();
                    else if(word.length() != len + 1){
                        status = false;
                        break;
                    }
                    else
                        len = word.length();
                }
                word = "";
            }
        }

        if(status)
            System.out.println("IT IS A SNOWBALL STRING");
        else
            System.out.println("IT IS NOT A SNOWBALL STRING");
    }
}
