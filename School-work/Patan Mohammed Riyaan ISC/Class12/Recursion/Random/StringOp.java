package Recursion.Random;
import java.util.Scanner;

class StringOp{
    String str;
    String msk;
    String nstr;

    public StringOp(){
        str = new String();
        msk = new String();
        nstr = new String();
    }

    public void accept(){
        Scanner in = new Scanner(System.in);
        System.out.print("ORIGINAL STRING: ");
        str = in.nextLine().toLowerCase();
        System.out.print("MASK STRING: ");
        msk = in.nextLine().toLowerCase();
    }

    public void form(){
        for(int i = 0; i < str.length(); i++){
            char ch = str.charAt(i);
            if(msk.indexOf(ch) == -1)
                nstr += ch;
        }
    }

    public void display(){
        System.out.println("ORIGINAL STRING: " + str);
        System.out.println("NEWLY FORMED STRING: " + nstr);
    }

    public static void main(String[] args){
        StringOp obj = new StringOp();
        obj.accept();
        obj.form();
        obj.display();
    }
}
