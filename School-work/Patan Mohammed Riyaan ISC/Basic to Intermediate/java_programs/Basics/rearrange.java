package java_programs.Basics;

import java.util.*;
class rearrange
{
    String txt;
    String cxt;
    int len;
   rearrange()
    {
       txt=" ";
       cxt=" ";
       len=0;
    }
    void read()
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a word");
        txt=sc.nextLine();
        txt=txt.toUpperCase();
    }
    void convert()
    {
        char ch0 = txt.charAt(0);
        if(ch0 =='A'||ch0 =='E'||ch0 =='I'||ch0 =='O'||ch0 =='U')
        {
            cxt=txt+"Y";
        }
        else{
            for(int i=0;i<len;i++)
            {
                ch0=txt.charAt(i);
                if(ch0 =='A'||ch0 =='E'||ch0 =='I'||ch0 =='O'||ch0 =='U')
                {
                    cxt=txt.substring(0,i)+txt.substring(i)+"C";
                }
            }
        }

    }
    void display()
    {
        System.out.println("The word entered : \t"+txt);
        System.out.println("The rearranged word : \t"+cxt);
        System.exit(0);
    }
    public static void main(String args[])
    {
        rearrange ag= new rearrange();
        ag.read();
        ag.convert();
        ag.display();
    }
}
