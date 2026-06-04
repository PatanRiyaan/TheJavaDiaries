package Recursion.Random;
import java.util.Scanner;
class Anagrams{
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        System.out.print("Enter first string: ");
        String a = in.nextLine().toUpperCase();
        System.out.print("Enter second string: ");
        String b = in.nextLine().toUpperCase();
        if(!valid(a) || !valid(b)){
            System.out.println("INVALID CHARACTERS IN STRING. INVALID INPUT");
            return;
        }
        a = removeSpaces(a);
        b = removeSpaces(b);
        boolean status = true;
        while(a.length() > 0){
            String x = "" + a.charAt(0);
            a = a.replace(x, "");
            b = b.replace(x, "");
            if(a.length() != b.length()){
                status = false;
                break;
            }
        }
        if(status)
            System.out.println("STRINGS ARE ANAGRAMS");
        else
            System.out.println("STRINGS ARE NOT ANAGRAMS");
    }
    public static boolean valid(String s){
        for(int i = 0; i < s.length(); i++){
            char ch = s.charAt(i);

            if(!Character.isWhitespace(ch) && !Character.isLetter(ch))
                return false;
        }
        return true;
    }
    public static String removeSpaces(String s){
        String str = "";
        for(int i = 0; i < s.length(); i++){
            if(!Character.isWhitespace(s.charAt(i)))
                str += s.charAt(i);
        }
        return str;
    }
}
